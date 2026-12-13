/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fabia
 */
    


package SistemaAdopcion;

public class Gato extends Mascota {

    private String color;

    public Gato(int codigo, String nombre, int edad,
                String sexo, String observaciones, String color) {

        super(codigo, nombre, "Gato", edad, sexo, observaciones);
        this.color = color;
    }

    @Override
    public void registrar() {
        System.out.println("Gato registrado correctamente.");
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Color: " + color);
    }
}
