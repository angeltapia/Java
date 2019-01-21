package com.angeltapia.jsf.validate;

import javax.faces.bean.ManagedBean;

/**
 *
 * @author AngeL
 */
@ManagedBean
public class StudentOne {
    
    private String nombre;
    private String apellido;
    private String email;

    public StudentOne() {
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
    
}
