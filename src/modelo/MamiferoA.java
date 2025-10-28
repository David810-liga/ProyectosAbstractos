/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class MamiferoA extends AnimalesA {
    private String raza;
    private String pelaje;
    private boolean tipo; // terrestre o acuático
    private int numExtremidades;
    private int numDientes;

    public MamiferoA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                     String alimentacion, boolean genero, String colorOjos, int expectativaVida,
                     String raza, String pelaje, boolean tipo, int numExtremidades, int numDientes) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida);
        this.raza = raza;
        this.pelaje = pelaje;
        this.tipo = tipo;
        this.numExtremidades = numExtremidades;
        this.numDientes = numDientes;
    }

    public MamiferoA() {}

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public String getPelaje() { return pelaje; }
    public void setPelaje(String pelaje) { this.pelaje = pelaje; }

    public boolean isTipo() { return tipo; }
    public void setTipo(boolean tipo) { this.tipo = tipo; }

    public int getNumExtremidades() { return numExtremidades; }
    public void setNumExtremidades(int numExtremidades) { this.numExtremidades = numExtremidades; }

    public int getNumDientes() { return numDientes; }
    public void setNumDientes(int numDientes) { this.numDientes = numDientes; }

    @Override
    public void imprimir() {
        System.out.println("MAMIFERO:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Raza: " + raza);
        System.out.println("Pelaje: " + pelaje);
        System.out.println("Numero de dientes: " + numDientes);
        System.out.println("Habitat: " + getHabitat());
        System.out.println();
    }
}


