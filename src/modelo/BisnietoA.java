/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class BisnietoA extends NietoA {
    private String atributo1;

    public BisnietoA(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, NietoA padre, String atributo1) {
        super(nombres, apellidos, edad, direccion, anioNacimiento, padre);
        this.atributo1 = atributo1;
    }

    public BisnietoA() {}

    public String getAtributo1() { return atributo1; }
    public void setAtributo1(String atributo1) { this.atributo1 = atributo1; }

    @Override
    public void imprimir() {
        System.out.println("BISNIETO:");
        System.out.println("Nombre: " + getNombres() + " " + getApellidos());
        System.out.println("Edad: " + getEdad());
        System.out.println("Direccion: " + getDireccion());
        System.out.println("Anio Nacimiento: " + getAnioNacimiento());
        System.out.println("Atributo1: " + atributo1);
        System.out.println();
    }
}


