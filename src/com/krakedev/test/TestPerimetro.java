package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestPerimetro {

	public static void main(String[] args) {
		Figura f1=new Cuadrado("Cuadrado","Rojo",5);
		Figura f2=new Rectangulo("Rectangulo","Azul",4,7);
		Figura f3=new Triangulo("Triangulo","Amarillo",5,6,7);
		Figura f4=new TrianguloRectangulo("TrianguloRectangulo","Negro",7,8);
		Figura f5=new Hexagono("Hexagono","Blanco",5);
		Graficador g1=new Graficador();
		g1.graficar(f1);
		g1.graficar(f2);
		g1.graficar(f3);
		g1.graficar(f4);
		g1.graficar(f5);		

	}

}
