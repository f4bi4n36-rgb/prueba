/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author fabia
 */

 
package SistemaAdopcion;

public class Mascota {

    private int codigo;
    private String nombre;
    private String especie;
    private int edad;
    private String sexo;
    private String estado;
    private String observaciones;

    public Mascota(int codigo, String nombre, String especie,
                   int edad, String sexo, String observaciones) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.sexo = sexo;
        this.estado = "Disponible";
        this.observaciones = observaciones;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void registrar() {
        System.out.println("Mascota registrada correctamente.");
    }

    public void mostrarFicha() {
        System.out.println("\n--- DATOS DE LA MASCOTA ---");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad);
        System.out.println("Sexo: " + sexo);
        System.out.println("Estado: " + estado);
        System.out.println("Observaciones: " + observaciones);
    }
}
