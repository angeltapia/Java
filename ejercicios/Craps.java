package com.angeltapia.demos;

import java.util.Random;

public class Craps {
	
	enum EstadoGame {GANA,PIERDE, CONTINUA};
	
	private Random dadoLanzado = new Random();
	
	
	public void jugar() {
		
		int sumatoria = this.tirarDados();
		int puntos = 0;
		EstadoGame estado;
		
		switch (sumatoria) {
		case 7:
		case 11:
			estado = EstadoGame.GANA;						
			break;
		case 2:
		case 3:
		case 12:
			estado = EstadoGame.PIERDE;
		default:
			puntos = sumatoria;
			estado = EstadoGame.CONTINUA;
			break;
		}
		
		System.out.println("suma dados es: " + sumatoria+", estado: " + estado);
		
		while(estado == EstadoGame.CONTINUA) {
			
			int denuevo = this.tirarDados();
			
			if(denuevo == puntos) {
				estado = EstadoGame.GANA;
			}else if(denuevo == 7) {
				estado = EstadoGame.PIERDE;
			}
			
			System.out.println("suma dados es: " + denuevo+", estado: " + estado);
			
		}
		
	}


	private int tirarDados() {
		int dado1 = 1 + dadoLanzado.nextInt(5);
		int dado2 = 1 + dadoLanzado.nextInt(5);
		int sumatoria = dado1 + dado2;
		System.out.printf("Dados 1:%d, 2:%d\n",dado1,dado2);
		System.out.println("suma dados es: "+sumatoria);
		return sumatoria;
	}
	
	

}
