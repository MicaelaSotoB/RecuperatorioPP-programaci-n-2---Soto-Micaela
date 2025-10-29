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
public class Postre extends Producto implements IVendible {
    
    private TipoPostre tipoPostre;

    public Postre(String nombre, double precio, Fabricante fabricante, TipoPostre tipoPostre) {
        super(nombre, precio, fabricante);
        this.tipoPostre = tipoPostre;
    }
    
    public double getPrecioTotal(){
        if (this.tipoPostre == TipoPostre.TIRAMISU){
            return this.precio*1.20;
        }
        else if (this.tipoPostre == TipoPostre.HELADO){
            return this.precio*1.15;
        }
        else if (this.tipoPostre == TipoPostre.FLAN){
            return this.precio*1.10;
        }
        return this.precio;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Tipo postre: " + this.tipoPostre).append(System.lineSeparator());
        sb.append("Precio total: " + this.getPrecioTotal());
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + Objects.hashCode(this.tipoPostre);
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
        final Postre other = (Postre) obj;
        return this.tipoPostre == other.tipoPostre;
    }
    
    
}
