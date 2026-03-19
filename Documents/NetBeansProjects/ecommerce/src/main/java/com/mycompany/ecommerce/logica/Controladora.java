package com.mycompany.ecommerce.logica;

import com.mycompany.ecommerce.persistencia.ControladoraPersistencia;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.swing.JOptionPane;

public class Controladora {

    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
//    
//    controlPersis.crearProducto(prod);  //----->>  esto no lo toma, pero dentro de la funcion de abajo si. Raro
//    
//        public void crearProd(Producto prod){
//        controlPersis.crearProducto(prod);
//    }

    // CREACIONES
    public void crearProd(Producto prodIngresado) throws Exception {
        
        
        
        for (Producto productoEnBaseDatos : controlPersis.traerLista() ){
            if (productoEnBaseDatos.getNombre().equals(prodIngresado.getNombre()) && productoEnBaseDatos.getTipo().equals(prodIngresado.getTipo())){
                productoEnBaseDatos.setStock(productoEnBaseDatos.getStock() + prodIngresado.getStock());
                controlPersis.editarProducto(productoEnBaseDatos);
                return;
            }
        }
        
        controlPersis.crearProducto(prodIngresado);
    }

    
    
    // ELMINACIONES
    public void eliminarProd(int id) {
        controlPersis.eliminarProducto(id);
    }

    
    
    // TRAER LISTAS
    public List<Producto> traerListaProductos() {
        return controlPersis.traerLista();
    }

    
    
    public List<Electronico> traerListaProductosElectronicos() {
        List<Electronico> listaTemporal = new ArrayList<>();

        for (Producto prod : controlPersis.traerLista()) {
            if (prod instanceof Electronico) {

                listaTemporal.add((Electronico) prod);

            }

        }
        return listaTemporal;
    }

    public List<Supermercado> traerListaProductosSupermercado() {
        List<Supermercado> listaTemporal = new ArrayList<>();

        for (Producto prod : controlPersis.traerLista()) {
            if (prod instanceof Supermercado) {

                listaTemporal.add((Supermercado) prod);

            }

        }
        return listaTemporal;
    }
    
    
    // MODIFICACIONES 
    
    
    public void venderProd(int id, int cantidad) throws Exception{
        
        Producto prod = controlPersis.encontrarProducto(id);
        if (prod.getStock()>=cantidad){
            prod.setStock(prod.getStock()-cantidad);
            controlPersis.editarProducto(prod);
        }else {
            throw new Exception("Stock insuficiente. Solo quedan " + prod.getStock() + " unidades de este producto.");
        }
        
        
        
        
        
    }
    
    // **************VALIDACIONES*****************
    
    

}
