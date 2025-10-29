/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.Objects;

/**
 *
 * @author Mica
 */
public class Pizza extends Producto implements IVendible{
    private TipoPizza sabor;
    private TamanoPizza tamano;

    public Pizza(String nombre, double precio, Fabricante fabricante, TipoPizza sabor, TamanoPizza tamano) {
        super(nombre, precio, fabricante);
        this.sabor = sabor;
        this.tamano = tamano;
    }

    public Pizza(String nombre, double precio, String nombreFabricante, String ciudadFabricante, int antiguedadFabricante, TipoPizza sabor, TamanoPizza tamano) {
        super(nombre, precio, nombreFabricante, ciudadFabricante, antiguedadFabricante);
        this.sabor = sabor;
        this.tamano = tamano;
    }
    public double getPrecioTotal(){
        if (this.tamano == TamanoPizza.CHICA){
            return this.precio*1.05;
        }
        else if (this.tamano == TamanoPizza.MEDIANA){
            return this.precio*1.10;
        }
        else if (this.tamano == TamanoPizza.GRANDE){
            return this.precio*1.20;
        }
        return this.precio;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Tamaño pizza: " + this.tamano).append(System.lineSeparator());
        sb.append("Sabor pizza: " + this.sabor).append(System.lineSeparator());
        sb.append("Precio total: " + this.getPrecioTotal());
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 41 * hash + Objects.hashCode(this.sabor);
        hash = 41 * hash + Objects.hashCode(this.tamano);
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
        final Pizza other = (Pizza) obj;
        if (this.sabor != other.sabor) {
            return false;
        }
        return this.tamano == other.tamano;
    }
    
}
    
