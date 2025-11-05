package com.ivancarrillo.listadeimagenes.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.ivancarrillo.listadeimagenes.app.Utils;
import com.ivancarrillo.listadeimagenes.model.Fruta;
import com.ivancarrillo.listadeimagenes.adapters.NameAdapter;
import com.ivancarrillo.listadeimagenes.R;

import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmResults;

public class MainActivity extends AppCompatActivity {

    Realm realm;
    RecyclerView recyclerView;
    TextView textView;
    FloatingActionButton button;
    NameAdapter nameAdapter;
    RealmResults<Fruta> frutas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        textView = (TextView) findViewById(R.id.headerCambio);
        button = (FloatingActionButton) findViewById(R.id.floatingButton);

        realm = Realm.getDefaultInstance();

        frutas = realm.where(Fruta.class).findAll();

        nameAdapter = new NameAdapter(frutas, new NameAdapter.OnItemClickListener() {
            @Override
            public void OnClick(Fruta fruta) {
                Toast.makeText(MainActivity.this, fruta.getNombre(), Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(nameAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cambiarLayout();
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.anadirElementoALaBBDD();
            }
        });

        frutas.addChangeListener(new RealmChangeListener<RealmResults<Fruta>>() {
            @Override
            public void onChange(RealmResults<Fruta> frutas) {
                nameAdapter.notifyDataSetChanged();
            }
        });

        realm.close();

    }
    private void cambiarLayout(){

        if (nameAdapter.getEsLineal()) {
            nameAdapter.setEsLineal(false);
            recyclerView.setAdapter(nameAdapter);
            recyclerView.setLayoutManager(new GridLayoutManager(this,2));
            textView.setText("Grid Layout");

        } else {
            nameAdapter.setEsLineal(true);
            recyclerView.setAdapter(nameAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            textView.setText("Linear Layout");
        }
    }
}