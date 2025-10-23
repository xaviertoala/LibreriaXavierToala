
package com.mycompany.libreria_xaviertoala;

import java.util.ArrayList;

public class Libreria_XavierToala {

    public static void main(String[] args) {
        
        //Estructura estaticas para los autores (5)
        Autor [] autores = new Autor [5];
        //Datos registro autor, para el constructor
        Autor datosAutor1 = new Autor ("Zarco", "Colombia");
        Autor datosAutor2 = new Autor ("Pame", "Colombia");
        Autor datosAutor3 = new Autor ("Xavier", "Colombia");
        Autor datosAutor4 = new Autor ("Pedro", "Colombia");
        Autor datosAutor5 = new Autor ("Elcejas", "Colombia");
        
        autores[0]= datosAutor1;
        autores[1]= datosAutor2;
        autores[2]= datosAutor3;
        autores[3]= datosAutor4;
        autores[4]= datosAutor5;
       
        //Constructor tipos libros
        TiposLibros tiposLibros1 = new TiposLibros ("La bella y la bestia", datosAutor1, "Romantico", 2000);
        TiposLibros tiposLibros2 = new TiposLibros ("Romeo y Julieta", datosAutor2, "Romantico", 4000);
        TiposLibros tiposLibros3 = new TiposLibros ("50 sombras de xavier", datosAutor3, "Romantico", 6000);
        TiposLibros tiposLibros4 = new TiposLibros ("Fundamentos de programacion", datosAutor4, "Romantico", 8000);
        TiposLibros tiposLibros5 = new TiposLibros ("Boxeo desde 0", datosAutor5, "Romantico", 10000);
        
        //Estructura dinamica para los libros
        ArrayList<TiposLibros> x = new ArrayList<>();
        x.add(tiposLibros1);
        x.add(tiposLibros2);
        x.add(tiposLibros3);
        x.add(tiposLibros4);
        x.add(tiposLibros5);
                
        //for (TiposLibros tiposLibros : x) {
            System.out.println("Libros"+ x);
            
       // }
        
        
       
        
        
        
    }
}
