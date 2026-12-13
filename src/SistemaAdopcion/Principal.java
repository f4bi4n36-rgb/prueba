/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fabia
 */


package SistemaAdopcion;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        SistemaAdopcion sistema = new SistemaAdopcion();

        int opcion = 0;
        int numeroAdopcion = 1;

        do {
            System.out.println("\n===== SISTEMA DE ADOPCIÓN =====");
            System.out.println("1. Registrar mascota");
            System.out.println("2. Buscar mascota");
            System.out.println("3. Listar mascotas");
            System.out.println("4. Eliminar mascota");
            System.out.println("5. Registrar adoptante");
            System.out.println("6. Procesar adopción");
            System.out.println("7. Listar adopciones");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {

                    case 1:
                        System.out.println("\n--- REGISTRAR MASCOTA ---");
                        System.out.println("1. Perro");
                        System.out.println("2. Gato");
                        System.out.println("3. Ave");
                        System.out.print("Seleccione el tipo: ");

                        int tipo = Integer.parseInt(teclado.nextLine());

                        if (tipo < 1 || tipo > 3) {
                            System.out.println("Tipo incorrecto.");
                            break;
                        }

                        System.out.print("Ingrese el código: ");
                        int codigo = Integer.parseInt(teclado.nextLine());

                        System.out.print("Ingrese el nombre: ");
                        String nombre = teclado.nextLine();

                        System.out.print("Ingrese la edad: ");
                        int edad = Integer.parseInt(teclado.nextLine());

                        System.out.print("Ingrese el sexo: ");
                        String sexo = teclado.nextLine();

                        System.out.print("Ingrese las observaciones: ");
                        String observaciones = teclado.nextLine();

                        Mascota mascota;

                        if (tipo == 1) {
                            System.out.print("Ingrese la raza: ");
                            String raza = teclado.nextLine();

                            mascota = new Perro(codigo, nombre, edad,
                                    sexo, observaciones, raza);

                        } else if (tipo == 2) {
                            System.out.print("Ingrese el color: ");
                            String color = teclado.nextLine();

                            mascota = new Gato(codigo, nombre, edad,
                                    sexo, observaciones, color);

                        } else {
                            System.out.print("Ingrese el tipo de ave: ");
                            String tipoAve = teclado.nextLine();

                            mascota = new Ave(codigo, nombre, edad,
                                    sexo, observaciones, tipoAve);
                        }

                        sistema.registrarMascota(mascota);
                        break;

                    case 2:
                        System.out.print("Ingrese el código de la mascota: ");
                        int codigoBuscar = Integer.parseInt(teclado.nextLine());

                        Mascota encontrada = sistema.buscarMascota(codigoBuscar);

                        if (encontrada != null) {
                            encontrada.mostrarFicha();
                        } else {
                            System.out.println("Mascota no encontrada.");
                        }
                        break;

                    case 3:
                        sistema.listarMascotas();
                        break;

                    case 4:
                        System.out.print("Ingrese el código para eliminar: ");
                        int codigoEliminar = Integer.parseInt(teclado.nextLine());

                        sistema.eliminarMascota(codigoEliminar);
                        break;

                    case 5:
                        System.out.println("\n--- REGISTRAR ADOPTANTE ---");

                        System.out.print("Ingrese la identificación: ");
                        String identificacion = teclado.nextLine();

                        System.out.print("Ingrese el nombre completo: ");
                        String nombreAdoptante = teclado.nextLine();

                        System.out.print("Ingrese la dirección: ");
                        String direccion = teclado.nextLine();

                        System.out.print("Ingrese el teléfono: ");
                        String telefono = teclado.nextLine();

                        System.out.print("Ingrese la experiencia: ");
                        String experiencia = teclado.nextLine();

                        Adoptante adoptante = new Adoptante(
                                identificacion,
                                nombreAdoptante,
                                direccion,
                                telefono,
                                experiencia
                        );

                        sistema.registrarAdoptante(adoptante);
                        break;

                    case 6:
                        System.out.println("\n--- PROCESAR ADOPCIÓN ---");

                        System.out.print("Ingrese la fecha: ");
                        String fecha = teclado.nextLine();

                        System.out.print("Ingrese el código de la mascota: ");
                        int codigoMascota = Integer.parseInt(teclado.nextLine());

                        System.out.print("Ingrese la identificación del adoptante: ");
                        String idAdoptante = teclado.nextLine();

                        sistema.procesarAdopcion(
                                numeroAdopcion,
                                fecha,
                                codigoMascota,
                                idAdoptante
                        );

                        numeroAdopcion++;
                        break;

                    case 7:
                        sistema.listarAdopciones();
                        break;

                    case 8:
                        sistema.salir();
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido.");
                opcion = 0;
            }

        } while (opcion != 8);

        teclado.close();
    }
}
