/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nominaempleado;

/**
 *
 * @author hugoa
 */
public class Empleado {
    private String nombre;
    private String apellido;
    private double salarioMensual;

    // Constructor
    public Empleado(String nombre, String apellido, double salarioMensual) {
        this.nombre = nombre;
        this.apellido = apellido;
        if (salarioMensual < 0) {
            this.salarioMensual = 8500.00;
        } else {
            this.salarioMensual = salarioMensual;
        }
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual < 0) {
            this.salarioMensual = 8500.00;
        } else {
            this.salarioMensual = salarioMensual;
        }
    }

    // Método para imprimir información
    public void imprimirInformacion() {
        System.out.println("Nombre Completo: " + nombre + " " + apellido);
        System.out.println("Salario Mensual: " + salarioMensual);
        System.out.println();
    }
}
