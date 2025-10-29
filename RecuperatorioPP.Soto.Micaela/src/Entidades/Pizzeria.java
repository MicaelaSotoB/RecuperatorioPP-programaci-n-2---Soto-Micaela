/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author Mica
 */
public class Pizzeria{
    private String nombre;
    private int capacidad;
    private ArrayList<Producto> productos;

    public Pizzeria(String nombre) {
        this.nombre = nombre;
        this.capacidad = 3;
        this.productos = new ArrayList<>();
    }
    
    public Pizzeria(String nombre, int capacidad) {
        this(nombre);
        this.capacidad = capacidad;
    }
    
    private boolean sonIguales(Producto p){
        return productos.contains(p);
    }
    
    public void agregar(Producto p){
        if(capacidad == this.productos.size()){
            System.out.println("No se puede agregar mas");
        } else{
            this.productos.add(p);
        }
    }

    private double getPrecioProductos(TipoProducto tipoProducto){
        if(tipoProducto == TipoProducto.PIZZAS){
            return this.getPrecioDePizzas();
        } else if (tipoProducto == TipoProducto.POSTRES){
            return this.getPrecioDePostres();
        } else if (tipoProducto == TipoProducto.TODOS){
            return this.getPrecioTotal();
        }
        return 0;
    }
    private double getPrecioDePizzas(){
        double sumatoria = 0;
        for(Producto producto : productos){
            if(producto instanceof Pizza){
                sumatoria += ((Pizza) producto).getPrecioTotal();
            } 
        }
        return sumatoria;
    }
     private double getPrecioDePostres(){
        double sumatoria = 0;
        for(Producto producto : productos){
            if(producto instanceof Postre){
                sumatoria += ((Postre) producto).getPrecioTotal();
            } 
        }
        return sumatoria;
    }
      private double getPrecioTotal(){
          return this.getPrecioDePizzas() + this.getPrecioDePostres();
    }
    
    // Falta implementar iterator, toString y los precios.

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pizzeria{");
        sb.append("nombre=").append(nombre);
        sb.append(", capacidad=").append(capacidad);
        sb.append(", productos=");
        for(Producto producto : productos){
            sb.append(producto);
        }
        sb.append("Precio de postres: ").append(this.getPrecioDePostres());
        sb.append("Precio de pizzas: ").append(this.getPrecioDePizzas());
        sb.append("Precio total: ").append(this.getPrecioTotal());
                
        sb.append('}');
        return sb.toString();
    }

}
