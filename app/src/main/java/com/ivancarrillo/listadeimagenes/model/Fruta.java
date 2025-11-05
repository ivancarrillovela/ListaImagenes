package com.ivancarrillo.listadeimagenes.model;

import com.ivancarrillo.listadeimagenes.app.MyApp;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Fruta extends RealmObject {
    @PrimaryKey
    int id;
    String nombre;
    int imagen;

    public Fruta(){
    }
    public Fruta(String nombre, int imagen) {
        this.id = MyApp.frutaId.incrementAndGet();
        this.nombre = nombre;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }
    public int getImagen() {
        return imagen;
    }
}
