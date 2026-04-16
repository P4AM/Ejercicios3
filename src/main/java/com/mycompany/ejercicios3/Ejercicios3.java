/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicios3;

/**
 *
 * @author A4pga
 */
public class Ejercicios3 {
    
    public static void main(String[] args) {
        //Declaramos nuestras variables a mostrar
        double espacio,gascalculo,salarioB,impuesto,salarioN;
        
        //Hallamos el espacio recorrido usando la velocidad inicial, tiempo y aceleracion
        Movil miMovil = new Movil(2, 3, 2);
        espacio = miMovil.EspacioRecorrido();
        System.out.println("Espacio recorrido: " + espacio + "m");
        
        //Hallamos la presion de un gas ideal, empleando temperatura, numero de moles, y volumen
        GasIdeal miGasIdeal = new GasIdeal(10, 2.25, 8);
        gascalculo = miGasIdeal.Presion();
        System.out.println("La presion es: " + gascalculo);
        
        //Calculamos el sueldo bruto, el impuesto y el sueldo neto de un trabajador
        //empleamos para esto su nombre, horas trabajadas, y el precio por horas
        Trabajador miTrabajador = new Trabajador("Juan",8,25.8);
        salarioB = miTrabajador.SalarioBruto();
        impuesto = miTrabajador.Impuesto();
        salarioN = miTrabajador.SalarioNeto();
        System.out.println("El salario Bruto es: " + salarioB);
        System.out.println("El impuesto es: " + impuesto);
        System.out.println("El salario Neto es: " + salarioN);
        
    }
}
