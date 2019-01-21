package com.angeltapia.com.beans;

import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.event.AjaxBehaviorEvent;

/**
 *
 * @author AngeL
 */
@ManagedBean
@RequestScoped
public class CiudadBean {
    
    private String codPais;
    private String codCiudad;
    private String ciudad;
    private List<String> lstCiudad = new ArrayList<String>();

    public String getCodPais() {
        return codPais;
    }

    public void setCodPais(String codPais) {
        this.codPais = codPais;
    }

    public String getCodCiudad() {
        return codCiudad;
    }

    public void setCodCiudad(String codCiudad) {
        this.codCiudad = codCiudad;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public List<String> getLstCiudad() {
        return lstCiudad;
    }

    public void setLstCiudad(List<String> lstCiudad) {
        this.lstCiudad = lstCiudad;
    }
    
    
    public void cargarCiudades(AjaxBehaviorEvent event){
        
        switch(codPais){
            
            case "1":
                lstCiudad.add("LIMA");
                lstCiudad.add("AREQUIPA");
                break;
            case "2":
                lstCiudad.add("BOGOTA");
                lstCiudad.add("CARTAGENA");
                break;                        
        }
        
    }
    
    
}
