package com.ivancarrillo.listadeimagenes.app;

import android.app.Application;

import com.ivancarrillo.listadeimagenes.model.Fruta;

import java.util.concurrent.atomic.AtomicInteger;

import io.realm.Realm;
import io.realm.RealmConfiguration;
import io.realm.RealmObject;
import io.realm.RealmResults;
import io.realm.internal.Util;

public class MyApp extends Application {

    public static AtomicInteger frutaId = new AtomicInteger(); // Uno por cada id diferente

    public void onCreate(){

        super.onCreate();
        setUpRealmConfig();
        Realm realm = Realm.getDefaultInstance();

        frutaId = getIdByTable(realm, Fruta.class); // Uno por cada id diferente

        realm.close();

    }
    private void setUpRealmConfig() {

        Realm.init(getApplicationContext());
        RealmConfiguration config = new RealmConfiguration
                .Builder()
                .deleteRealmIfMigrationNeeded()
                .build();
        Realm.setDefaultConfiguration(config);

    }
    private <T extends RealmObject> AtomicInteger getIdByTable(Realm realm, Class<T> anyClass){

        RealmResults<T> results = realm.where(anyClass).findAll();

        realm.beginTransaction();
        realm.deleteAll();
        realm.commitTransaction();

        Utils.insertarFrutasEnBBDD();

        if (results.size()>0){
            return new AtomicInteger(results.max("id").intValue());
        }else{
            return  new AtomicInteger(0);
        }

    }

}
