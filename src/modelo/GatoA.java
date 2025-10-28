/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class GatoA extends FelinoA {

    public GatoA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                 String alimentacion, boolean genero, String colorOjos, int expectativaVida,
                 String raza, String pelaje, boolean tipo, int numExtremidades, int numDientes) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida,
              raza, pelaje, tipo, numExtremidades, numDientes);
    }

    public GatoA() {}

    public void maulla() {
        System.out.println(getNombre() + " dice: Miau!");
    }

    @Override
    public void imprimir() {
        System.out.println("GATO:");
        System.out.println("Nombre: " + getNombre());
        maulla();
        System.out.println();
    }
}


