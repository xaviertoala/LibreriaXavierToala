package com.mycompany.libreria_xaviertoala;

import java.util.ArrayList;

public class Biblioteca {

    private static Autor[] autores;
    private ArrayList<TiposLibros> libros;

    public Biblioteca() {
        this.autores = new Autor[5];
        this.libros = new ArrayList<>();

        autores[0] = new Autor("Zarco", "Colombia");
        autores[1] = new Autor("Pame", "Colombia");
        autores[2] = new Autor("Xavier", "Colombia");
        autores[3] = new Autor("Pedro", "Colombia");
        autores[4] = new Autor("Elcejas", "Colombia");

    }

    public void agregarLibros(TiposLibros libro) {     
        libros.add(libro);   
    }
    public void actualizarLibro (int index,TiposLibros libro){
        libros.set(index, libro);
    }

    public void mostrarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No existen libros agregados.");
        } else {
            for (TiposLibros x : libros) {
                System.out.println(x);
            }
        }
    }
    
    //METODO PARA TOMAR AUTOR POR POSICION.
    public static Autor obtenerAutor (int indice){
        
        if (indice >= 0 && indice < autores.length){
            return autores[indice];
        }
        return null; 
    }

}
