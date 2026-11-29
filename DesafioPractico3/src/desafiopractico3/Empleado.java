/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafiopractico3;

/**
 *
 * @author Bryan Nuñez
 */

// Clase abstracta base que define los datos comunes de cualquier empleado
public abstract class Empleado {
    
    // Atributos básicos comunes a todos los empleados
    private String nombre;
    private String apellido;
    private String cedula;
    private int cantidadHijos;
    
    // Constructor para inicializar los datos comunes del empleado
    public Empleado(String nombre, String apellido, String cedula, int cantidadHijos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.cantidadHijos = cantidadHijos;
    }
    
    // Métodos abstractos que cada tipo de empleado debe implementar según su regla
    public abstract double calcularSueldo();
    public abstract String getTipoEmpleado();
    
    // Métodos de acceso (getters) para consultar los atributos privados
    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public String getCedula() {
        return cedula;
    }
    
    public int getCantidadHijos() {
        return cantidadHijos;
    }
}
