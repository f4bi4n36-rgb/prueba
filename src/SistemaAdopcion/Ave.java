/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fabia
 */

package SistemaAdopcion;

public class Ave extends Mascota {

    private String tipoAve;

    public Ave(int codigo, String nombre, int edad,
               String sexo, String observaciones, String tipoAve) {

        super(codigo, nombre, "Ave", edad, sexo, observaciones);
        this.tipoAve = tipoAve;
    }

    @Override
    public void registrar() {
        System.out.println("Ave registrada correctamente.");
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Tipo de ave: " + tipoAve);
    }
}
