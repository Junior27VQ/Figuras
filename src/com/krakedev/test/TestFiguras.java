package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		Figura f1=new Figura("Mara","Amarillo");
		Cuadrado c1=new Cuadrado("Cul","Rojo");
		Triangulo t1=new Triangulo("Lich","Azul");
		
		System.out.println(f1);
		System.out.println(c1);
		System.out.println(t1);
		
	}

}
