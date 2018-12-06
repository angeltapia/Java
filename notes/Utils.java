package com.angeltapia.utils;

import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author AngeL
 */
public class Utils {
    
    private static final String ALPHA_NUMERIC_STRING = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    
    public static boolean isNumeric(String numero){
    try{
        Integer.parseInt(numero);
        return true;
    }catch(NumberFormatException e){
        return false;
    }
    
    }
    
    public static String limpiarCadena(String cadena) {
    String limpio =null;
    String ultraLimpio = null;
    if (cadena !=null) {
        String valor = cadena;
//        valor = valor.toUpperCase();
        // Normalizar texto para eliminar acentos, dieresis, cedillas y tildes
        limpio = Normalizer.normalize(valor, Normalizer.Form.NFD);
        // Quitar caracteres no ASCII excepto la enie, interrogacion que abre, exclamacion que abre, grados, U con dieresis.
        limpio = limpio.replaceAll("[^\\p{ASCII}]", "");
        // Regresar a la forma compuesta, para poder comparar la enie con la tabla de valores
//        limpio = Normalizer.normalize(limpio, Normalizer.Form.NFC);
        ultraLimpio = limpio.replaceAll("[^a-zA-Z0-9\\s+]", "");
    }
    
    
    
    return ultraLimpio;
    
    }
    
    public static String validaCadena(String cadena){
        
        String limpio = cadena.replaceAll("[^a-zA-Z0-9\\s+]", "");
        
        return limpio;
        
    }
    
    
    public static String fechaFormat(Date fecha){
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String fechaFormat = sdf.format(fecha);
        return fechaFormat;
    }

    public static String randomAlphaNumeric(int count) {
        StringBuilder builder = new StringBuilder();

      while (count-- != 0) {
         int character = (int) (Math.random() * ALPHA_NUMERIC_STRING.length());
         builder.append(ALPHA_NUMERIC_STRING.charAt(character));
      }
      return builder.toString();
    }
    
    
}
