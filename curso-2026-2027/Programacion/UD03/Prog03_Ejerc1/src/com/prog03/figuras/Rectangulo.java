package com.prog03.figuras;

public class Rectangulo {

    /**
     * Representa un rectángulo mediante base y altura.
     * Permite calcular su área, comprobar si es cuadrado y contar
     * cuántos objetos se han creado.
     */

    private double base;
    private double altura;
    private static int creados;

    public Rectangulo(){
        base = 0;
        altura = 0;

        creados++;
    }

    public Rectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;

        creados++;
    }
    public double getBase(){
        return base;
    }
    public double getAltura(){
        return altura;
    }
    public void setBase(double base){
        this.base = base;
    }
    public void setAltura(double altura){
        this.altura = altura;
    }
    public double getArea(){
        return base * altura;
    }
    public boolean isCuadrado(){
        return base == altura;
    }
    public String rectToString(){
        return "Rectángulo de base " + base + " y altura " + altura;
    }
    public static int getCreados(){
        return creados;
    }

    
}
