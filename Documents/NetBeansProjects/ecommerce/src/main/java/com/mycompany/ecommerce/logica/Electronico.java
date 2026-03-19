
package com.mycompany.ecommerce.logica;

import javax.persistence.Entity;

@Entity
public class Electronico extends Producto{
    
  
    private String marca;

    public Electronico() {
    }

    

    public Electronico(String tipo, String marca, int id, String nombre, double precio, int stock) {
        super(tipo, id, nombre, precio, stock);
        this.marca = marca;
    }

   

  

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String getDescription() {
        return "Electronico - " + this.getTipo() + " - "+ marca;
    }
    
    
    
}
