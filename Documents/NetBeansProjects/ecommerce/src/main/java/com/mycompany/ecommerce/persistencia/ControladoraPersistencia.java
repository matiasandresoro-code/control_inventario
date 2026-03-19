 
package com.mycompany.ecommerce.persistencia;

import com.mycompany.ecommerce.logica.Electronico;
import com.mycompany.ecommerce.logica.Producto;
import com.mycompany.ecommerce.logica.Supermercado;
import com.mycompany.ecommerce.persistencia.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ControladoraPersistencia {
    
    ProductoJpaController prodJPA = new ProductoJpaController();
    
    
    
    
    
    // CREACIONES (create
    
    public void crearProducto(Producto prod){
        prodJPA.create(prod);
    }
    
   
    
    // ELIMINACIONES (delete
    
     public void eliminarProducto(int id) {
        try {
            prodJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

  
    // MOSTRAR  (read)

    public List<Producto> traerLista() {
        return prodJPA.findProductoEntities();
    }
    
    public Producto encontrarProducto(int id){
        return prodJPA.findProducto(id);
    }

    
    // EDITAR (update)
    
    public void editarProducto(Producto producto) throws NonexistentEntityException, Exception{
        prodJPA.edit(producto);
    }

   

   
    
    
}
