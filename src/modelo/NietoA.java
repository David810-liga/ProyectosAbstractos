/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class NietoA extends PadreA {
    private PadreA padre;

    public NietoA(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, PadreA padre) {
        super(nombres, apellidos, edad, direccion, anioNacimiento, padre.getPadre());
        this.padre = padre;
    }

    public NietoA() {}

    public PadreA getPadre() { return padre; }
    public void setPadre(PadreA padre) { this.padre = padre; }

    @Override
    public void imprimir() {
        System.out.println("NIETO:");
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


