package com.angeltapia.com.hello;

import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;

/**
 *
 * @author AngeL
 */
@ManagedBean
public class Student {
    
    private String nombre;
    private String apellido;
    private String country;
    List<String> paises;
    private String favoriteLang;
    private String[] favLangs;

    //no-arg
    public Student() {
        paises = new ArrayList<>();
        paises.add("Brazil");
        paises.add("Perú");
        paises.add("España");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<String> getPaises() {
        return paises;
    }

    public String getFavoriteLang() {
        return favoriteLang;
    }

    public void setFavoriteLang(String favoriteLang) {
        this.favoriteLang = favoriteLang;
    }

    public String[] getFavLangs() {
        return favLangs;
    }

    public void setFavLangs(String[] favLangs) {
        this.favLangs = favLangs;
    }
    
    
    
    
}
