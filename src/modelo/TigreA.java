/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class TigreA extends FelinoA {

    public TigreA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                  String alimentacion, boolean genero, String colorOjos, int expectativaVida,
                  String raza, String pelaje, boolean tipo, int numExtremidades, int numDientes) {
        super(nombre, habitat, respiracion, peso, tamaño, alimentacion, genero, colorOjos, expectativaVida,
              raza, pelaje, tipo, numExtremidades, numDientes);
    }

    public TigreA() {}

    public void chuff() {
        System.out.println(getNombre() + " hace un sonido amistoso: chuff!");
    }

    public void gruñen() {
        System.out.println(getNombre() + " esta gruniendo.");
    }

    @Override
    public void imprimir() {
        System.out.println("TIGRE:");
        chuff();
        gruñen();
        System.out.println();
    }
}


