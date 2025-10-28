/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.*;

public class PrincipalTodo {
    public static void main(String[] args) {
        // ===== FIGURAS GEOMÉTRICAS =====
        System.out.println("\n=== FIGURAS GEOMETRICAS ===");
        CuadradoA cuadrado = new CuadradoA(1, "Cuadrado Abstracto", 5.0);
        cuadrado.calcularArea();
        cuadrado.calcularPerimetro();
        cuadrado.imprimirDatos();
        System.out.println(cuadrado.toString());

        // ===== FAMILIA ABSTRACTA =====
        System.out.println("\n=== FAMILIA ABSTRACTA ===");
        AbueloA abuelo = new AbueloA("Carlos", "Erazo", 77, "Ibarra", 1948) {
            @Override
            public void imprimir() {
                System.out.println("ABUELO:");
                System.out.println("Nombre: " + getNombres() + " " + getApellidos());
                System.out.println("Edad: " + getEdad());
                System.out.println("Direccion: " + getDireccion());
                System.out.println("Anio Nacimiento: " + getAnioNacimiento());
                System.out.println();
            }
        };

        PadreA padre = new PadreA("David", "Erazo", 50, "Ibarra", 1975, abuelo);
        NietoA nieto = new NietoA("Gabriel", "Erazo", 25, "Ibarra", 2000, padre);
        BisnietoA bisnieto = new BisnietoA("Salvador", "Erazo", 5, "Ibarra", 2020, nieto, "Juega futbol");

        abuelo.imprimir();
        padre.imprimir();
        nieto.imprimir();
        bisnieto.imprimir();

        // ===== ANIMALES ABSTRACTOS =====
        System.out.println("\n=== ANIMALES ABSTRACTOS ===");
        PerroA perro = new PerroA("Firulais", "Ciudad", "Pulmonar", 20.5, 0.6,
                                  "Carnívoro", true, "Marrones", 15,
                                  "Labrador", "Corto", true, 4, 42, "Amigable");

        LoboA lobo = new LoboA("Akela", "Bosque", "Pulmonar", 50, 1.2,
                               "Carnívoro", true, "Grises", 16,
                               "Salvaje", "Espeso", true, 4, 48, "Líder de manada");

        GatoA gato = new GatoA("Michi", "Casa", "Pulmonar", 5, 0.3,
                               "Carnívoro", false, "Verdes", 18,
                               "Siames", "Corto", true, 4, 30);

        TigreA tigre = new TigreA("Shere Khan", "Selva", "Pulmonar", 220, 2.8,
                                  "Carnívoro", true, "Amarillos", 25,
                                  "Bengala", "Rayado", true, 4, 40);

        AguilaA aguila = new AguilaA("Aquila", "Montañas", "Pulmonar", 6, 0.9,
                                     "Carnívoro", true, "Amarillos", 20);

        TruchaA trucha = new TruchaA("Rainbow", "Río", "Branquial", 2, 0.4,
                                     "Omnívoro", false, "Negros", 10);

        perro.imprimir();
        lobo.imprimir();
        gato.imprimir();
        tigre.imprimir();
        aguila.imprimir();
        trucha.imprimir();
    }
}


