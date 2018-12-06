package pe.com.crediventbasic.util;

import java.awt.Component;
import java.awt.Desktop;
import java.io.File;
import java.math.RoundingMode;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import javax.swing.JOptionPane;

/**
 *
 * @author AngeL
 */
public class Utilitario {
    
    public static Timestamp getFechaActual(){
        
         Calendar calendar = Calendar.getInstance();
//        java.util.Date fechaActual = calendar.getTime();
//        long fechaMilisegundos = fechaActual.getTime();
//        java.sql.Date fecha = new Date(fechaMilisegundos);
        java.sql.Timestamp fecha= new java.sql.Timestamp(calendar.getTimeInMillis());
        return fecha;
        
    }
    
    public static String fechaHoyCadena(String format){
        Timestamp hoy = getFechaActual();
        String fechaActual = new SimpleDateFormat(format).format(hoy);
        return fechaActual;
    }
    
    
    public static void mensajeCampoVacio(Component x){
        JOptionPane.showMessageDialog(x, "Por favor complete los campos obligatorios","Error",JOptionPane.ERROR_MESSAGE);
    }
    
    
    public static String sumaRestaTiempo(String tiempo, int cantidad){
        
        Timestamp fechaActual = getFechaActual();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fechaActual);
        
        switch(tiempo){
            
            case "DIA":
                calendar.add(Calendar.DAY_OF_YEAR, cantidad);
                break;
            case "MES":
                calendar.add(Calendar.MONTH, cantidad);
                break;
            case "ANIO":
                calendar.add(Calendar.YEAR, cantidad);
                break;
                            
        }
        
        Timestamp nuevaFecha = new Timestamp(calendar.getTimeInMillis());
        String formatFecha = new SimpleDateFormat("yyyy-MM-dd").format(nuevaFecha);
        
        return formatFecha;
        
    }
    
    
    public static boolean isDateCorrect(String dateString){
        
        try {
            
            DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
            df.setLenient(false);
            df.parse(dateString);
            return true;
            
            
        } catch (ParseException e) {
            return false;
        }
        
    }
    
    /**
     * 
     * @param fechaValid en formato dd-MM-yyyy
     * @return String en formato yyyy-MM-dd
     */
    public static String fechaMysql(String fechaValid){
        
         String[] splitx = fechaValid.split("-");
         String otraFecha = splitx[2] + "-" + splitx[1] + "-" + splitx[0];
         return otraFecha;
        
    }
    
    
    public static boolean comparaFechas(String fecha1, String fecha2){
        
        boolean valido = false;
        
         SimpleDateFormat formateador = new SimpleDateFormat("yyyy-MM-dd");
         
         try{
             
         java.util.Date fechax1 = formateador.parse(fecha1);
         java.util.Date fechax2 = formateador.parse(fecha2);
         
         System.out.println("Fechax1: " + fechax1);
         System.out.println("Fechax2: " + fechax2);
         
         if(fechax2.after(fechax1) || fechax1.equals(fechax2)){
              System.out.println("Fechax2 is after Fechax1");
              valido = true;
         }
         
         
         }catch(ParseException e){
             
         }
         
         return valido;
        
    }
    
    
    public static String formatNumDoc(int numero, String ceros){
        String cadena = String.valueOf(numero);
        String numeroFormat = ceros.substring(cadena.length()) + cadena;
        
        return numeroFormat;
        
    }
    
    
    public static String formarNumberDecimal(double numero){
        
        Locale currentLocale =Locale.getDefault();
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(currentLocale);
        symbols.setDecimalSeparator('.');
        
        DecimalFormat df = new DecimalFormat("#.00",symbols);
        df.setRoundingMode(RoundingMode.HALF_UP);
        String result = "";
        if(numero > 0){
            result = df.format(numero);
        }
        
        return result;
        
    }
    
    
    public static boolean abrirArchivo(String rutaArchivo){
        
        boolean respuesta = false;
        try {
            File archivo = new File(rutaArchivo);
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();
                if (archivo.exists()) {
                    respuesta = true;
                    desktop.open(archivo);
                }
            }
            
        } catch (Exception e) {
            respuesta = false;
        }        
        return  respuesta;
    }
    
}
