/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fabia
 */


package SistemaAdopcion;

public class Perro extends Mascota {

    private String raza;

    public Perro(int codigo, String nombre, int edad,
                 String sexo, String observaciones, String raza) {

        super(codigo, nombre, "Perro", edad, sexo, observaciones);
        this.raza = raza;
    }

    @Override
    public void registrar() {
        System.out.println("Perro registrado correctamente.");
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Raza: " + raza);
    }
}
