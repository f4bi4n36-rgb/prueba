/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fabia
 */


package SistemaAdopcion;

public class Adopcion {

    private int numero;
    private String fecha;
    private String estado;
    private Mascota mascota;
    private Adoptante adoptante;

    public Adopcion(int numero, String fecha,
                    Mascota mascota, Adoptante adoptante) {

        this.numero = numero;
        this.fecha = fecha;
        this.estado = "En proceso";
        this.mascota = mascota;
        this.adoptante = adoptante;
    }

    public void procesarAdopcion() {
        estado = "En proceso";
    }

    public void confirmarAdopcion() {
        estado = "Confirmada";
        mascota.setEstado("Adoptada");
    }

    public void mostrarAdopcion() {
        System.out.println("\n--- DATOS DE LA ADOPCIÓN ---");
        System.out.println("Número: " + numero);
        System.out.println("Fecha: " + fecha);
        System.out.println("Mascota: " + mascota.getNombre());
        System.out.println("Adoptante: " + adoptante.getNombre());
        System.out.println("Estado: " + estado);
    }
}
