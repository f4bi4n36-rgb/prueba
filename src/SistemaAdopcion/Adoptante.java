/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fabia
 */


package SistemaAdopcion;

public class Adoptante {

    private String identificacion;
    private String nombre;
    private String direccion;
    private String telefono;
    private String experiencia;

    public Adoptante(String identificacion, String nombre,
                     String direccion, String telefono,
                     String experiencia) {

        this.identificacion = identificacion;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.experiencia = experiencia;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void registrar() {
        System.out.println("Adoptante registrado correctamente.");
    }

    public void consultarDatos() {
        System.out.println("\n--- DATOS DEL ADOPTANTE ---");
        System.out.println("Identificación: " + identificacion);
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Experiencia: " + experiencia);
    }
}
