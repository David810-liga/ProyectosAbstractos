/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class PerroA extends CaninoA {
    private String atributo1;

    public PerroA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                  String alimentacion, boolean genero, String colorOjos, int expectativaVida,
                  String raza, String pelaje, boolean tipo, int numExtremidades, int numDientes,
                  String atributo1) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida,
              raza, pelaje, tipo, numExtremidades, numDientes);
        this.atributo1 = atributo1;
    }

    public PerroA() {}

    public String getAtributo1() { return atributo1; }
    public void setAtributo1(String atributo1) { this.atributo1 = atributo1; }

    public void ladra() {
        System.out.println(getNombre() + " esta ladrando.");
    }

    @Override
    public void imprimir() {
        System.out.println("PERRO:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Raza: " + getRaza());
        System.out.println("Atributo: " + atributo1);
        ladra();
        System.out.println();
    }
}


