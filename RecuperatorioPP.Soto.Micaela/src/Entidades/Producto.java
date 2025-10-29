/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.Objects;
import java.util.Random;

/**
 *
 * @author Mica
 */
public abstract class Producto {
    protected Fabricante fabricante;
    protected String nombre;
    protected double precio;
    protected int calorias;
    protected int tiempoPreparacion;
    protected Random generadorAleatorio;

    public Producto(String nombre, double precio, Fabricante fabricante) {
        this.nombre = nombre;
        this.precio = precio;
        this.fabricante = fabricante;
    }

    public Producto(String nombre, double precio, String nombreFabricante, String ciudadFabricante, int antiguedadFabricante) {
        this.nombre = nombre;
        this.precio = precio;
        this.fabricante = new Fabricante(nombreFabricante, ciudadFabricante, antiguedadFabricante);
        
    }
    
    {
        generadorAleatorio = new Random();
    }
    
    public int getCalorias(){
        if (this.calorias == 0){
            return this.generadorAleatorio.nextInt(200, 800);        
        }
        return this.calorias;
    }
    public int getTiempoPreparacion(){
        if (this.tiempoPreparacion == 0){
            return this.generadorAleatorio.nextInt(5, 20);
        }
        return this.tiempoPreparacion;
    }
    private String mostrar(Producto p){
        StringBuilder sb = new StringBuilder();
        sb.append(this.fabricante).append(System.lineSeparator());
        sb.append(this.nombre).append(System.lineSeparator());
        sb.append(this.precio).append(System.lineSeparator());
        sb.append(this.getCalorias()).append(System.lineSeparator());
        sb.append(this.getTiempoPreparacion()).append(System.lineSeparator());
        return sb.toString();
        
    }
    
    private static boolean sonIguales(Producto p1, Producto p2){
    return p1.equals(p2);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Producto other = (Producto) obj;
        if (!Objects.equals(this.nombre, other.nombre)) {
            return false;
        }
        return Objects.equals(this.fabricante, other.fabricante);
    }
    
    @Override
    public String toString(){
        return this.mostrar(this);
    }
}
