package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;

public class TestGraficador {

	public static void main(String[] args) {
		Figura f1=new Figura("Mara","Amarillo");
		Cuadrado c1=new Cuadrado("Cul","Rojo");
		Triangulo t1=new Triangulo("Lich","Azul");
		Rectangulo r1=new Rectangulo("Holl","Berde");
		Graficador g1=new Graficador();
		g1.graficar(f1);
		g1.graficar(c1);
		g1.graficar(t1);
		g1.graficar(r1);

	}

}
