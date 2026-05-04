package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		Figura f1=new Figura();
		f1.setNombre("Mario");
		f1.setColor("Marron");
		Cuadrado c1=new Cuadrado();
		Triangulo t1=new Triangulo();
		
		System.out.println(c1);
		System.out.println(t1);
		
	}

}
