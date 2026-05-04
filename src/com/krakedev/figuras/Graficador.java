package com.krakedev.figuras;

public class Graficador {
	public void graficar(Figura figura) {
		int perimetro=figura.calcularPerimetro();
		System.out.println("Graficador "+figura.getNombre()+" de color "+figura.getColor()+
				"\n Perimetro: "+perimetro);
	}

}
