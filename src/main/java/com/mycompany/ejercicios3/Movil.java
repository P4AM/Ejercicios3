/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicios3;

/**
 *
 * @author A4pga
 */
/*Crear la clase Movil con atributos velocidadInicial, tiempo y acelearacion. Debe tener un
método que permita calcular el espacio recorrido por un móvil.*/
public class Movil {
    //creacion de los atributos
    private int velocidadInicial, tiempo, aceleracion;
    
    public Movil (int velocidadInicial,int tiempo, int aceleracion){
        
        this.velocidadInicial = velocidadInicial;
        this.aceleracion = aceleracion;
        this.tiempo = tiempo;
    }
    
    public int getAceleracion(){
        return aceleracion;
    }
    
    public int getTiempo(){
        return tiempo;
    }
    public int getVelocidadInicial(){
        return velocidadInicial;
    }
    
    public void setVelocidadInicial(int velocidadInicial){
        this.velocidadInicial = velocidadInicial;
    }
    public void setAceleracion(int aceleracion){
        this.aceleracion = aceleracion;
    }
    public void setTiempo(int tiempo){
        this.tiempo = tiempo;
    }
    
    public double EspacioRecorrido(){
        double espareco;
        espareco = velocidadInicial*tiempo + (aceleracion*Math.pow(tiempo,2))/2;
        return espareco;
    }
}
