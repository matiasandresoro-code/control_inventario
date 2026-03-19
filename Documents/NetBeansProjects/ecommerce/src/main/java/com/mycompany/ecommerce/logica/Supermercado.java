
package com.mycompany.ecommerce.logica;

import javax.persistence.Entity;







@Entity
public class Supermercado extends Producto{
    
    

    public Supermercado(String tipo, int id, String nombre, double precio, int stock) {
        super(tipo, id, nombre, precio, stock);
        
       
    }

    public Supermercado() {
        
    }

  

 


    @Override
    public String getDescription() {
        return "Supermercado - "+ this.getTipo();
    }



  
    
    
    
    
    
}
