/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class LoboA extends CaninoA {
    private String atributo1;

    public LoboA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                 String alimentacion, boolean genero, String colorOjos, int expectativaVida,
                 String raza, String pelaje, boolean tipo, int numExtremidades, int numDientes,
                 String atributo1) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida,
              raza, pelaje, tipo, numExtremidades, numDientes);
        this.atributo1 = atributo1;
    }

    public LoboA() {}

    public void aulla() {
        System.out.println(getNombre() + " esta aullando a la luna.");
    }

    @Override
    public void imprimir() {
        System.out.println("LOBO:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Pelaje: " + getPelaje());
        aulla();
        System.out.println();
    }
}

