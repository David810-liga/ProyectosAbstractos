/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class PadreA extends AbueloA {
    private AbueloA padre;

    public PadreA(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, AbueloA padre) {
        super(nombres, apellidos, edad, direccion, anioNacimiento);
        this.padre = padre;
    }

    public PadreA() {}

    public AbueloA getPadre() { return padre; }
    public void setPadre(AbueloA padre) { this.padre = padre; }

    @Override
    public void imprimir() {
        System.out.println("PADRE:");
        System.out.println("Nombre: " + getNombres() + " " + getApellidos());
        System.out.println("Edad: " + getEdad());
        System.out.println("Direccion: " + getDireccion());
        System.out.println("Anio Nacimiento: " + getAnioNacimiento());
        if (padre != null) {
            System.out.println("Padre: " + padre.getNombres());
        }
        System.out.println();
    }
}


