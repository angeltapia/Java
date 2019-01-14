package com.angeltapia.demos;

import java.util.Random;

public class EncuestaArray2 {

	public static void main(String[] args) {
		
		int[] calif = new int[11];
		
		Random x = new Random();
		for (int i = 0; i < 40; i++) {
			int rpta = 1 + x.nextInt(9);
			System.out.println("el voto "+(i+1)+" es: " + rpta);
			calif[rpta]++;
		}
		
		System.out.println("============================");
		for(int j=1;j<calif.length;j++) {				
			System.out.println("Opción "+j+": "+calif[j]);
			
		}
		
		

	}

}
