/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class CuadradoA extends FiguraGeometricaA {
    private double lado;

    public CuadradoA(int idFigura, String nombre, double lado) {
        super(idFigura, nombre);
        this.lado = lado;
    }

    public CuadradoA() {}

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        double area = lado * lado;
        setArea(area);
        return area;
    }

    @Override
    public double calcularPerimetro() {
        double perimetro = 4 * lado;
        setPerimetro(perimetro);
        return perimetro;
    }

    @Override
    public String toString() {
        return "CuadradoA:\n" +
               "ID Figura: " + getIdFigura() + "\n" +
               "Nombre: " + getNombre() + "\n" +
               "Lado: " + lado + "\n" +
               "Area: " + getArea() + "\n" +
               "Perimetro: " + getPerimetro();
    }
}


    



