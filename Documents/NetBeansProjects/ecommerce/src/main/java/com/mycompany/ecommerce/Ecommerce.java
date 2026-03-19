
package com.mycompany.ecommerce;

import com.mycompany.ecommerce.igu.Principal;
import com.mycompany.ecommerce.logica.Controladora;
import com.mycompany.ecommerce.logica.Electronico;
import com.mycompany.ecommerce.logica.Producto;
import com.mycompany.ecommerce.logica.Supermercado;


public class Ecommerce {

    public static void main(String[] args) {
        
        Controladora control = new Controladora();
        
        Principal pantalla = new Principal();
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
//        
        
//        Electronico elec1 = new Electronico("Aire Acondicionado", "Hisense", 0, "AG154BV", 1300000, 1);
//        Supermercado sup1 = new Supermercado("Manteca", 0, "La Paulina", 1700, 2);
//        
////        
//        control.crearElec(elec1);
//        control.crearSup(sup1);
//        
        //control.eliminarElect(5);
        
        
    }
}
