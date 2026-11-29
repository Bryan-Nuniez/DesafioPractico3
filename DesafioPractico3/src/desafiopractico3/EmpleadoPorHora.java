/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafiopractico3;

/**
 *
 * @author Bryan Nuñez
 */
// Subclase que representa a un empleado remunerado por horas trabajadas
public class EmpleadoPorHora extends Empleado {

    // Atributo específico con el total de horas trabajadas en el mes
    private int horasTrabajadas;

    // Constructor que recibe los datos básicos y las horas trabajadas
    public EmpleadoPorHora(String nombre, String apellido, String cedula, int cantidadHijos, int horasTrabajadas) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.horasTrabajadas = horasTrabajadas;
    }

    // Calcula el sueldo multiplicando las horas trabajadas por la tarifa de 100 Bs.
    @Override
    public double calcularSueldo() {
        return horasTrabajadas * 100;
    }

    // Retorna la etiqueta descriptiva del tipo de empleado
    @Override
    public String getTipoEmpleado() {
        return "Empleado Por Hora";
    }

    // Retorna la cantidad de horas trabajadas
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
}
