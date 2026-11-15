package com.prog03.principal;
import com.prog03.figuras.Rectangulo;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner lector = new Scanner (System.in);
        System.out.print("Introduce la base del rectángulo: ");

        double base = Double.parseDouble(lector.nextLine().strip());
        System.out.print("Introduce la altura del rectángulo: ");
        double altura = Double.parseDouble(lector.nextLine().strip());
        lector.close();

}
    
}
