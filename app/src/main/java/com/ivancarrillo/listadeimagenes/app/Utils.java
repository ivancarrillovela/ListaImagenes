package com.ivancarrillo.listadeimagenes.app;

import com.ivancarrillo.listadeimagenes.R;
import com.ivancarrillo.listadeimagenes.model.Fruta;

import io.realm.Realm;

public class Utils {
    public static void insertarFrutasEnBBDD(){

        Realm realm = Realm.getDefaultInstance();

        Fruta f1 = new Fruta("Platano",(R.drawable._587617));
        Fruta f2 = new Fruta("Manzana",(R.drawable._587609));
        Fruta f3 = new Fruta("Uva",(R.drawable._587643));
        Fruta f4 = new Fruta("Naranja",(R.drawable._587668));
        Fruta f5 = new Fruta("Kiwi",(R.drawable._587650));
        Fruta f6 = new Fruta("Pera",(R.drawable._587682));
        Fruta f7 = new Fruta("Aguacate",(R.drawable._587673));
        Fruta f8 = new Fruta("Limón",(R.drawable._587655));

        realm.beginTransaction();

        realm.copyToRealmOrUpdate(f1);
        realm.copyToRealmOrUpdate(f2);
        realm.copyToRealmOrUpdate(f3);
        realm.copyToRealmOrUpdate(f4);
        realm.copyToRealmOrUpdate(f5);
        realm.copyToRealmOrUpdate(f6);
        realm.copyToRealmOrUpdate(f7);
        realm.copyToRealmOrUpdate(f8);

        realm.commitTransaction();

    }
    public static void anadirElementoALaBBDD(){

        Realm realm = Realm.getDefaultInstance();

        realm.beginTransaction();
        realm.copyToRealmOrUpdate(new Fruta("Fresa",(R.drawable._587687)));
        realm.commitTransaction();

    }

}
