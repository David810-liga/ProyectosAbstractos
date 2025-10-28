/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class AguilaA extends AveA {

    public AguilaA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                   String alimentacion, boolean genero, String colorOjos, int expectativaVida) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida);
    }

    public AguilaA() {}

    @Override
    public void imprimir() {
        System.out.println("AGUILA:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Caza en el aire.");
        System.out.println();
    }
}


