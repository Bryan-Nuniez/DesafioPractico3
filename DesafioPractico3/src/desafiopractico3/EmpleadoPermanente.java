/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafiopractico3;

/**
 *
 * @author Bryan Nuñez
 */

// Subclase que representa a un empleado de planta permanente
public class EmpleadoPermanente extends Empleado {
    
    // Atributo específico de antigüedad en años
    private int aniosAntiguedad;
    
    // Constructor que recibe los datos básicos y la antigüedad del empleado
    EmpleadoPermanente(String nombre, String apellido, String cedula, int cantidadHijos, int aniosAntiguedad) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.aniosAntiguedad = aniosAntiguedad;
    }
    
    // Se calcula el sueldo sumando base fija (20.000), bono por hijos y bono por antigüedad
    @Override
    public double calcularSueldo() {
        return 20000 + (getCantidadHijos() * 1000) + (aniosAntiguedad * 1000);
    }
    
    // Retorna la etiqueta descriptiva del tipo de empleado
    @Override
    public String getTipoEmpleado() {
        return "Empleado de Planta Permanente";
    }
    
    // Retorna los años de antigüedad del empleado
    public int getAniosAntiguedad() {
        return aniosAntiguedad;
    }
}
