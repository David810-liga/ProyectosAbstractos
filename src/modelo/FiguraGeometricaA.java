/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public abstract class FiguraGeometricaA {
    private int idFigura;
    private String nombre;
    private double area;
    private double perimetro;

    public FiguraGeometricaA(int idFigura, String nombre) {
        this.idFigura = idFigura;
        this.nombre = nombre;
    }

    public FiguraGeometricaA() {}

    public int getIdFigura() {
        return idFigura;
    }

    public void setIdFigura(int idFigura) {
        this.idFigura = idFigura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    // Métodos abstractos que deben implementarse en las subclases
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    // Método común para mostrar datos
    public void imprimirDatos() {
        System.out.println("Figura Geometrica: " + nombre);
        System.out.println("ID: " + idFigura);
    }
}



