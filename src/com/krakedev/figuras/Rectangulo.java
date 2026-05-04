package com.krakedev.figuras;

public class Rectangulo extends Figura {
	private int base;
	private int altura;
	public Rectangulo(String nombre, String color) {
		super(nombre, color);
	}
	public Rectangulo(int base, int altura) {
		this.base=base;
		this.altura=altura;
	}
	public int calcularPerimetro() {
		return 2*base+2*altura;
	}

}
