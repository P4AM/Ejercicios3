/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicios3;

/**
 * @author A4pga
 */
/**Crear una clase GasIdeal con atributos temperatura, numeroDeMoles y volumen (litros).
Debe tener un método para calcular la presión.*/
public class GasIdeal {
    
    //declaramos nuestras variables a emplear para el calculo
    private double temperatura, numeroDeMoles, volumen;
    
    //Iniciamos nuestras variables
    public GasIdeal (double temperatura, double numeroDeMoles, double volumen){
        
        this.temperatura = temperatura;
        this.numeroDeMoles = numeroDeMoles;
        this.volumen = volumen;
        
    }
    
    //Creamos nuestros constructores
    public double getTemperatura(){
        return temperatura;
    }
    public double getNumeroDeMoles(){
        return numeroDeMoles;
    }
    public double getVolumen(){
        return volumen;
    }
    
    public void setTemperatura(double temperatura){
        this.temperatura = temperatura;
    }
    public void setNumeroDeMoles(double numeroDeMoles){
        this.numeroDeMoles = numeroDeMoles;
    }
    public void setVolumen(double volumen){
        this.volumen = volumen;
    }
    //Terminamos nuestros constructores
    
    //Creamos el metodo Presion para hallar la presion del gas ideal
    public double Presion(){
        double calculo;
        calculo = (numeroDeMoles*0.08206*temperatura)/volumen;
        return calculo;
    }
}
