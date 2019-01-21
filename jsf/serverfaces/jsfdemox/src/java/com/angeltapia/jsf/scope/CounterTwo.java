package com.angeltapia.jsf.scope;

import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;

/**
 *
 * @author AngeL
 */
@ManagedBean
@ApplicationScoped
public class CounterTwo {
    
    private int value = 0;

    public CounterTwo() {
    }
    
    public String incrementar(){
        value++;
        return "contador";
    }

    public int getValue() {
        return value;
    }
    
    
    
    
}
