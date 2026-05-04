package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;

public class TestPerimetro {

	public static void main(String[] args) {
		Figura f1=new Figura("Mara","Amarillo");
		Cuadrado c1=new Cuadrado("Cul","Rojo");
		Triangulo t1=new Triangulo("Lich","Azul");
		Rectangulo r1=new Rectangulo("Holl","Berde");
		Graficador g1=new Graficador();
		
		int resultado1=c1.calcularPerimetro();
		int resultado2=r1.calcularPerimetro();
		
		System.out.println("**********RESULTADO**************");
		System.out.println(resultado1);
		System.out.println(resultado2);
	}

}
