
package com.mycompany.libreria_xaviertoala;

import java.util.ArrayList;

public class Libreria_XavierToala {

    public static void main(String[] args) {
        
        Biblioteca miniBiblio = new Biblioteca ();
        System.out.println("LIBROS DISPONIBLES");
        
        //AGREGAR LIBROS
        TiposLibros tiposLibros1 = new TiposLibros ("La bella y la bestia",  miniBiblio.obtenerAutor(0), "Romantico", 2000);
        TiposLibros tiposLibros2 = new TiposLibros ("Romeo y Julieta", miniBiblio.obtenerAutor(1), "Romantico", 4000);
        TiposLibros tiposLibros3 = new TiposLibros ("50 sombras de xavier", miniBiblio.obtenerAutor(2), "Romantico", 6000);
        TiposLibros tiposLibros4 = new TiposLibros ("Fundamentos de programacion", miniBiblio.obtenerAutor(3), "Romantico", 8000);
        TiposLibros tiposLibros5 = new TiposLibros ("Boxeo desde 0", miniBiblio.obtenerAutor(4), "Romantico", 10000);
        TiposLibros tiposLibros6 = new TiposLibros ("x", miniBiblio.obtenerAutor(0), "X", 11);
        
        miniBiblio.agregarLibros(tiposLibros1);
        miniBiblio.agregarLibros(tiposLibros2);
        miniBiblio.agregarLibros(tiposLibros3);
        miniBiblio.agregarLibros(tiposLibros4);
        miniBiblio.agregarLibros(tiposLibros5);
        miniBiblio.agregarLibros(tiposLibros6);
        
        miniBiblio.mostrarLibros();
        
        System.out.println("\n LIBROS ACTUALIZADOS");
        
        //METODO PARA ACTUALIZAR INFORMACION DE LIBROS
        miniBiblio.actualizarLibro(1,tiposLibros5);
        
        miniBiblio.mostrarLibros();
        
        
       
        
        
        
    }
}
