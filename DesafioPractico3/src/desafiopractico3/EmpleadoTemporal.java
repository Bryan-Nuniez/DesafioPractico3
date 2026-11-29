/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafiopractico3;

/**
 *
 * @author Bryan Nuñez
 */


// Librería para el manejo de fechas sin hora
import java.time.LocalDate;

// Subclase que representa a un empleado contratado por tiempo definido
public class EmpleadoTemporal extends Empleado {

    // Atributos específicos del periodo de contratación
    private LocalDate fechaIngreso;
    private LocalDate fechaFinalizacionContrato;

    // Constructor que recibe los datos básicos y las fechas del contrato
    public EmpleadoTemporal(String nombre, String apellido, String cedula, int cantidadHijos, LocalDate fechaIngreso, LocalDate fechaFinalizacionContrato) 
    {
        super(nombre, apellido, cedula, cantidadHijos);
        this.fechaIngreso = fechaIngreso;
        this.fechaFinalizacionContrato = fechaFinalizacionContrato;
    }

    // Calcula el sueldo sumando base fija (18.000) más bono por cantidad de hijos
    @Override
    public double calcularSueldo() {
        return 18000 + (getCantidadHijos() * 1000);
    }

    // Retorna la etiqueta descriptiva del tipo de empleado
    @Override
    public String getTipoEmpleado() {
        return "Empleado Temporal";
    }

    // Retorna la fecha de ingreso del empleado
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    // Retorna la fecha de finalización del contrato
    public LocalDate getFechaFinalizacionContrato() {
        return fechaFinalizacionContrato;
    }
}
