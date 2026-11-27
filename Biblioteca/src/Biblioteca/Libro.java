/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

/**
 *
 * @author hugo
 */
public class Libro {
    private int idlibro;
    private String titulo;
    private String autor;
    private String editorial;
    private int anioPublicacion;
    private String categoria;
    private boolean disponible; 
    
    public Libro(){
        this.idlibro = 0;
        this.titulo = "Sin situlo";
        this.autor = "sin autor";
        this.editorial = "Sin editorial";
        this.anioPublicacion = 0;
        this.categoria = "Sin categoria";
        this.disponible = false;        //falso será que no está disponible      
    }
    public Libro(int idlibro, String titulo, String autor, String editorial, int anioPublicacion, String categoria, boolean disponible){
        this.idlibro = idlibro;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
        this.categoria = categoria;
        this.disponible = disponible;
    }

    /*Libro(int idusu2, String nombreu2, String apellidou2, String correou2, long telefonou2, String direccionu2) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }*/
    
    public int getIdlibro(){
        return idlibro;
    }
    public void setIdlibro(int idlibro){
        this.idlibro = idlibro;
    }
    public String getTitulo(){
        return titulo;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public String getAutor(){
        return autor;
    }
    public void setAutor(String autor){
        this.autor = autor;
    }
    public String getEditorial(){
        return editorial;
    }
    public void setEditorial(String editorial){
        this.editorial = editorial;
    }
    public int getAnioPublicacion(){
        return anioPublicacion;
    }
    public void setAnioPublicacion(int anioPublicacion){
        this.anioPublicacion = anioPublicacion;
    }
    public String getCategoria(){
        return categoria;
    }
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
    public boolean getDisponible(){
        return disponible;
    }
    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }
    
    
    public void mostrarInformacion(){
        System.out.println("");
        System.out.println("información del libro:");
        System.out.println("ID libro: "+ idlibro);
        System.out.println("Titulo: "+ titulo);
        System.out.println("Autor: "+ autor);
        System.out.println("Editorial: "+ editorial);
        System.out.println("Año de publicacion : "+ anioPublicacion);
        System.out.println("Categoria: "+ categoria);
        System.out.print("Disponibilidad: ");
        Disponibilidad();
        //System.out.println("Disponibilidad: "+ Disponibilidad());
        System.out.println("-----------");
    }
    
    public boolean prestarLibro(){
        this.disponible = false;
        return disponible;
    }
    
    public boolean devolverLibro(){
        this.disponible = true;
        return disponible;
    }
    
    public boolean Disponibilidad(){
        if(disponible){
            System.out.println("Libro Disponible");
        }else{
            System.out.println("Libro No disponible");
        }
        return disponible;
    }
    
}
