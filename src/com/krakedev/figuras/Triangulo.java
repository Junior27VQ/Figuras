package com.krakedev.figuras;

public class Triangulo extends Figura {
	private int a;
	private int b;
	private int c;

	public Triangulo(String nombre, String color) {
		super(nombre, color);
	}
	public Triangulo(String nombre, String color, int a, int b, int c) {
		super(nombre, color);
		this.a=a;
		this.b=b;
		this.c=c;
	}
	public int calcularPerimetro() {
		return a+b+c;
	}

}
