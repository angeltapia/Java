package com.angeltapia.demos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class DateTime {
	
	public static void main(String[] args) {
		DateTime dt = new DateTime();
		dt.useNow();
	}

	public void useNow() {
		
		LocalDate fechaHoy = LocalDate.now();
		LocalTime tiempoHoy = LocalTime.now();
		LocalDateTime fechaConTime = LocalDateTime.now();
		
		System.out.println("date: "+fechaHoy+", time: "+tiempoHoy);
		
		System.out.println("año: " + fechaHoy.getYear());
		
		LocalDate fechaUno = LocalDate.parse("2100-01-01");
		System.out.println("format: " + fechaUno);
		
		//compare
		
		if(fechaUno.isBefore(fechaHoy)) {
			System.out.println("es anterior");
		}
		
		//compareTo<0 devuelve true si es menor A<B, >0 after
		
		LocalDate faumentada = fechaHoy.plus(1,ChronoUnit.WEEKS);
		LocalDate freducida = fechaHoy.minus(4,ChronoUnit.WEEKS);
		
		LocalDate freducida2 = fechaHoy.minusDays(7);
		
		System.out.println("mas: "+faumentada+", menos: "+freducida+", freducida2: " +freducida2);
		
	}
	
	
	
	
	
}
