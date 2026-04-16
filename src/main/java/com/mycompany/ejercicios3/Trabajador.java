/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicios3;

/**
 * @author A4pga
 */
/*Crear la clase Trabajador con atributos nombre, precioHora y horasTrabajadas. Debe tener
los métodos para calcular el salario bruto, calcular el impuesto que son el 10 por ciento del
salario bruto y calcular el salario neto.*/
public class Trabajador {
    
    //Declaramos nuestros variables a emplear
    //en el calculo del sueldo bruto, impuesto y sueldo neto,
    //estas solo seran llamadas internamente
    private String nombre;
    private int horasTrabajadas;
    private double precioHora;
    //Declaramos las variables salarioBruto e impuesto para poder
    //emplearlas en mas de un metodo
    double salarioBruto;
    double impuesto;
    
    public Trabajador (String nombre, int horasTrabajadas, double precioHora){
        
        this.nombre = nombre;
        this.horasTrabajadas = horasTrabajadas;
        this.precioHora = precioHora;
    }
    //Creacion de los constructores
    public String getNombre(){
        return nombre;
    }
    public int getHorasTrabajadas(){
        return horasTrabajadas;
    }
    public double getPrecioHora(){
        return precioHora;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setHorasTrabajadas(int horasTrabajadas){
        this.horasTrabajadas = horasTrabajadas;
    }
    public void setPrecioHora(double precioHora){
        this.precioHora = precioHora;
    }
    //Creacion de los metodos SalarioBruto, Impuesto y SalarioNeto
    public double SalarioBruto(){
        
        salarioBruto = horasTrabajadas*precioHora;
        return salarioBruto;
    }
    public double Impuesto(){
        
        impuesto = salarioBruto*0.10;
        return impuesto;
    }
    public double SalarioNeto(){
        double salarioNeto;
        salarioNeto = salarioBruto - impuesto;
        return salarioNeto;
    }
}
