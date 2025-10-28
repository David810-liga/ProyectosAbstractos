/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class CaninoA extends MamiferoA {
    private int numDientes;

    public CaninoA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                   String alimentacion, boolean genero, String colorOjos, int expectativaVida,
                   String raza, String pelaje, boolean tipo, int numExtremidades, int numDientes) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida,
              raza, pelaje, tipo, numExtremidades, numDientes);
        this.numDientes = numDientes;
    }

    public CaninoA() {}

    public int getNumDientes() { return numDientes; }
    public void setNumDientes(int numDientes) { this.numDientes = numDientes; }

    @Override
    public void imprimir() {
        System.out.println("CANINO:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Numero de dientes: " + numDientes);
        System.out.println();
    }
}


