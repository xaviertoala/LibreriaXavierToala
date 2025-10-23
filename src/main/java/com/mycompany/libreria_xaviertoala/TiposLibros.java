
package com.mycompany.libreria_xaviertoala;

public class TiposLibros {
    
    //private String autor; 
    private String titulo; 
    private Autor tipoautor;
    private String genero;
    private double precio; 

    public TiposLibros(String titulo, Autor tipoautor, String genero, double precio) {
        this.titulo = titulo;
        this.tipoautor = tipoautor;
        this.genero = genero;
        this.precio = precio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getTipoautor() {
        return tipoautor;
    }

    public void setTipoautor(Autor tipoautor) {
        this.tipoautor = tipoautor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "TiposLibros{" + "titulo=" + titulo + ", tipoautor=" + tipoautor + ", genero=" + genero + ", precio=" + precio + '}';
    }

    
    
    //METODOS
    public boolean agregarLibros (TiposLibros tiposlibros){
        
        
        return true;
    }
   
    public void mostrarLibros (){
       
            
        
        
    }
    
}
