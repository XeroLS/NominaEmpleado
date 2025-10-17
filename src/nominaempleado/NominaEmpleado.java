/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nominaempleado;

import java.util.Scanner;

/**
 *
 * @author hugoa
 */
public class NominaEmpleado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);

        // Primer empleado
        System.out.println("Escribe los datos del primer Empleado");
        System.out.print("Nombre del Empleado: ");
        String nombre1 = entrada.nextLine();
        System.out.print("Apellido: ");
        String apellido1 = entrada.nextLine();
        System.out.print("Salario mensual: ");
        double salario1 = entrada.nextDouble();
        entrada.nextLine();

        Empleado emp1 = new Empleado(nombre1, apellido1, salario1);

        // Segundo empleado
        System.out.println("\nEscribe los datos del segundo Empleado");
        System.out.print("Nombre del Empleado: ");
        String nombre2 = entrada.nextLine();
        System.out.print("Apellido: ");
        String apellido2 = entrada.nextLine();
        System.out.print("Salario mensual: ");
        double salario2 = entrada.nextDouble();

        Empleado emp2 = new Empleado(nombre2, apellido2, salario2);

        System.out.println("\n### Datos del Empleado No. 1 ###");
        emp1.imprimirInformacion();

        System.out.println("### Datos del Empleado No. 2 ###");
        emp2.imprimirInformacion();
    }
    }
 
