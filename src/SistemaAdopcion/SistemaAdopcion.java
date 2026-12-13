/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author fabia
 */

package SistemaAdopcion;

import java.util.ArrayList;

public class SistemaAdopcion {

    private ArrayList<Mascota> mascotas;
    private ArrayList<Adoptante> adoptantes;
    private ArrayList<Adopcion> adopciones;

    public SistemaAdopcion() {
        mascotas = new ArrayList<>();
        adoptantes = new ArrayList<>();
        adopciones = new ArrayList<>();
    }

    public void registrarMascota(Mascota mascota) {

        if (buscarMascota(mascota.getCodigo()) != null) {
            System.out.println("Ese código ya está registrado.");
            return;
        }

        mascotas.add(mascota);
        mascota.registrar();
    }

    public Mascota buscarMascota(int codigo) {

        for (Mascota mascota : mascotas) {
            if (mascota.getCodigo() == codigo) {
                return mascota;
            }
        }

        return null;
    }

    public void listarMascotas() {

        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        for (Mascota mascota : mascotas) {
            mascota.mostrarFicha();
        }
    }

    public void eliminarMascota(int codigo) {

        Mascota mascota = buscarMascota(codigo);

        if (mascota == null) {
            System.out.println("Mascota no encontrada.");
        } else if (mascota.getEstado().equals("Adoptada")) {
            System.out.println("No se puede eliminar una mascota adoptada.");
        } else {
            mascotas.remove(mascota);
            System.out.println("Mascota eliminada correctamente.");
        }
    }

    public void registrarAdoptante(Adoptante adoptante) {

        if (buscarAdoptante(adoptante.getIdentificacion()) != null) {
            System.out.println("El adoptante ya está registrado.");
            return;
        }

        adoptantes.add(adoptante);
        adoptante.registrar();
    }

    public Adoptante buscarAdoptante(String identificacion) {

        for (Adoptante adoptante : adoptantes) {
            if (adoptante.getIdentificacion().equals(identificacion)) {
                return adoptante;
            }
        }

        return null;
    }

    public void procesarAdopcion(int numero, String fecha,
                                 int codigo, String identificacion) {

        Mascota mascota = buscarMascota(codigo);
        Adoptante adoptante = buscarAdoptante(identificacion);

        if (mascota == null) {
            System.out.println("La mascota no existe.");
            return;
        }

        if (adoptante == null) {
            System.out.println("El adoptante no existe.");
            return;
        }

        if (!mascota.getEstado().equals("Disponible")) {
            System.out.println("La mascota ya fue adoptada.");
            return;
        }

        Adopcion adopcion = new Adopcion(
            numero, fecha, mascota, adoptante
        );

        adopcion.procesarAdopcion();
        adopcion.confirmarAdopcion();

        adopciones.add(adopcion);

        System.out.println("Adopción realizada correctamente.");
    }

    public void listarAdopciones() {

        if (adopciones.isEmpty()) {
            System.out.println("No hay adopciones registradas.");
            return;
        }

        for (Adopcion adopcion : adopciones) {
            adopcion.mostrarAdopcion();
        }
    }

    public void salir() {
        System.out.println("Gracias por utilizar el sistema.");
    }
}
