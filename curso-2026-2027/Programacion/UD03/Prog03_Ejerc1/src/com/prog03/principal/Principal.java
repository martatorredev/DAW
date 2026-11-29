package com.prog03.principal;
import com.prog03.figuras.Rectangulo;
import java.util.Scanner;

/*
Crea dos rectángulos y muestra sus medidas,
sus áreas y si son cuadrados.
 */
public class Principal {
    public static void main(String[] args) {

        Scanner lector = new Scanner (System.in);
        System.out.print("Introduce la base del rectángulo: ");

        /* 
        La base y la altura se introducen con números y 
        usando el punto decimal.
        */ 
        double base = Double.parseDouble(lector.nextLine().strip());
        System.out.print("Introduce la altura del rectángulo: ");
        double altura = Double.parseDouble(lector.nextLine().strip());
        lector.close();

        Rectangulo rectangulo1 = new Rectangulo(base, altura);
        Rectangulo rectangulo2 = new Rectangulo();

        System.out.println("Rectángulo 1: " + rectangulo1.rectToString());
        System.out.printf(java.util.Locale.US, "Área del rectángulo 1: %.3f%n", rectangulo1.getArea());        
        System.out.println("¿Es cuadrado? " + rectangulo1.isCuadrado());

        rectangulo2.setBase(2.0);
        rectangulo2.setAltura(2.0);

        System.out.println("Rectángulo 2: " + rectangulo2.rectToString());
        System.out.println("Área del rectángulo 2: " + rectangulo2.getArea());
        System.out.println("¿Es cuadrado? " + rectangulo2.isCuadrado());

        System.out.println("Rectángulos creados: " + Rectangulo.getCreados());


}
    
}
