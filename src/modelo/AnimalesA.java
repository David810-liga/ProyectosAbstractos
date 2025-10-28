/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public abstract class AnimalesA {
    private String nombre;
    private String habitat;
    private String respiracion;
    private double peso;
    private double tamaño;
    private String alimentacion;
    private boolean genero; // true = macho, false = hembra
    private String colorOjos;
    private int expectativaVida;

    public AnimalesA(String nombre, String habitat, String respiracion, double peso, double tamaño, 
                     String alimentacion, boolean genero, String colorOjos, int expectativaVida) {
        this.nombre = nombre;
        this.habitat = habitat;
        this.respiracion = respiracion;
        this.peso = peso;
        this.tamaño = tamaño;
        this.alimentacion = alimentacion;
        this.genero = genero;
        this.colorOjos = colorOjos;
        this.expectativaVida = expectativaVida;
    }

    public AnimalesA() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public String getRespiracion() { return respiracion; }
    public void setRespiracion(String respiracion) { this.respiracion = respiracion; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getTamaño() { return tamaño; }
    public void setTamaño(double tamaño) { this.tamaño = tamaño; }

    public String getAlimentacion() { return alimentacion; }
    public void setAlimentacion(String alimentacion) { this.alimentacion = alimentacion; }

    public boolean isGenero() { return genero; }
    public void setGenero(boolean genero) { this.genero = genero; }

    public String getColorOjos() { return colorOjos; }
    public void setColorOjos(String colorOjos) { this.colorOjos = colorOjos; }

    public int getExpectativaVida() { return expectativaVida; }
    public void setExpectativaVida(int expectativaVida) { this.expectativaVida = expectativaVida; }

    // Método abstracto
    public abstract void imprimir();
}

