package com.ivancarrillo.listadeimagenes.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ivancarrillo.listadeimagenes.model.Fruta;
import com.ivancarrillo.listadeimagenes.R;

import java.util.List;

public class NameAdapter extends RecyclerView.Adapter<NameAdapter.NameHolder>{

    List<Fruta> listaDatos;
    OnItemClickListener onItemClickListener;
    boolean esLineal = true;

    public NameAdapter(List<Fruta> listaDatos, OnItemClickListener onItemClickListener) {
        this.listaDatos = listaDatos;
        this.onItemClickListener = onItemClickListener;
    }

    public void setEsLineal(boolean esLineal) {
        this.esLineal = esLineal;
    }

    public boolean getEsLineal() {
        return this.esLineal;
    }

    @NonNull
    public NameHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int escogerItem = this.esLineal ? R.layout.item_linear : R.layout.item_grid;
        View view = LayoutInflater.from(parent.getContext()).inflate(escogerItem, parent,false);
        return new NameHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NameAdapter.NameHolder holder, int position) {
        holder.assignData(listaDatos.get(position));
    }

    @Override
    public int getItemCount() {
        return listaDatos.size();
    }

    public class NameHolder extends RecyclerView.ViewHolder {

        private TextView text;
        private ImageView imageView;
        public NameHolder(@NonNull View itemView) {
            super(itemView);
            this.text = itemView.findViewById(R.id.txtItem);
            this.imageView = itemView.findViewById(R.id.imgItem);
        }

        public void assignData(Fruta fruta){
            text.setText(fruta.getNombre());
            imageView.setImageResource(fruta.getImagen());

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onItemClickListener.OnClick(fruta);
                }
            });
        }
    }

    public interface OnItemClickListener {
        public void OnClick(Fruta fruta);
    }
}
