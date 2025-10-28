/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class TruchaA extends PezA {

    public TruchaA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                   String alimentacion, boolean genero, String colorOjos, int expectativaVida) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida);
    }

    public TruchaA() {}

    @Override
    public void imprimir() {
        System.out.println("TRUCHA:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Vive en rios de agua dulce.");
        System.out.println();
    }
}

