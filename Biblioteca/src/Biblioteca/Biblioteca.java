/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

import java.util.ArrayList;
public class Biblioteca {
    //clase biblioteca
    //atributos
    //un arraylist es una estructura de datos de java que permite almacenar varios elemento sdentro de una misma coleccion
    //con ArrayList podemos agregar elementos, editarlos sin necesidad de definir un tamaño 
    //su tamaño puede crecer o disminuir dinamicamente conforme agregamos o eliminamos elementos 
    
    private ArrayList<Libro> libros; //<nombre de clase> nombre de variable
    private ArrayList<Usuario> usuarios;
    
    //constructor
    public Biblioteca(){
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }
    
    public Biblioteca(ArrayList<Libro> libros, ArrayList<Usuario> usuarios){
        this.libros = libros;
        this.usuarios = usuarios;
    }
    
    //metodos de acceso 
    public ArrayList<Libro> getLibros(){
        return libros;
    }
    public void setLibros(ArrayList<Libro> libros){
        this.libros = libros;
    }
    
    public ArrayList<Usuario> getUsuarios(){
        return usuarios;
    }
    public void setUsuarios(ArrayList<Usuario> usuarios){
        this.usuarios = usuarios;
    }
    
    
    //metodos para administrar libros 
    
    //agregar libro 
    public void agregarLibro(Libro libro){
        if(buscarLibro(libro.getIdlibro()) == null){
            this.libros.add(libro);
            System.out.println("libro agregado correctamente ");
        }else{
            System.out.println("ya exite un libro con esa id");
        }
    }
    
    //buscar un libro por su id
    public Libro buscarLibro(int idLibro){
        //permite recorrer arreglos for each
        //un for each es una estructura de programacion que recorre automaticamente  cada elemento de una coleccion 
        //tipo de dato nombre de la variable : decimos que vamos a recorrer el arreglo que definimos en la clase
        for(Libro l : this.libros){
            if(l.getIdlibro() == idLibro){
                return l;
            }
            System.out.println("idlibro: "+l.getIdlibro());
            System.out.println("Titulo: "+l.getTitulo());
            System.out.println("Autor: "+l.getAutor());
            System.out.println("Editorial: "+l.getEditorial());
            System.out.println("Año publicacion: "+l.getAnioPublicacion());
            System.out.println("Categoria: "+l.getCategoria());
            System.out.println("Disponibilidad: "+l.getDisponible());
        }
        return null;
    }
    
    //mostrar todos los libros
    public void mostrarLibros(){
        if(this.libros.isEmpty()){
            System.out.println("No hay libros registrados");
            return;
        }
        for(Libro libro : this.libros){
            libro.mostrarInformacion();
            System.out.println("--------");
        }
    }
    
    public void mostrarLibriosDisponibles(){
        boolean encontrado = false;
        for(Libro libro : libros){
            if(libro.Disponibilidad()){
                libro.mostrarInformacion();
                System.out.println("-------------------");
                encontrado = true;
            }
        }
        if(!encontrado){
            System.out.println("No hay libros disponibles");
        }
    }
    
    //eliminar libro por su ID 
    public void eliminarLibro(int idLibro){
        
        Libro libro = buscarLibro(idLibro);
        
        if(libro != null){
            
            if(libro.Disponibilidad()) {
                this.libros.remove(libro);
                System.out.println("libro eliminado correctamente");
            }else{
                System.out.println("no se puede eliminar un libro prestado");
            }
        }else{
            System.out.println("libro no encontrado");
        }
    }
    
    public void consultarLibro(int idLibro){
        Libro libro = buscarLibro(idLibro);
        System.out.println();
        
        if(libro != null){
            libro.mostrarInformacion();
        }else{
            System.out.println("libro no encontrado ");
        }
        
    }
    
    //METODOS PARA ADMINISTRAR USUARIOS 
    
    //agregar usuario
    public void agregarUsuario(Usuario usuario){
        if(buscarUsuario(usuario.getIdUsuario()) == null){
            this.usuarios.add(usuario);
            System.out.println("usuario agregado correctamente");
        }else{
            System.out.println("ya existe un usuario con esa ID");
        }
    }
    
    //buscar un usuario por su ID
    public Usuario buscarUsuario(int idUsuario){
        for(Usuario usuario : usuarios){
            if(usuario.getIdUsuario() == idUsuario){
                return usuario;
            }
        }
        return null;
    }
    
    //Mostrar todos los usuarios
    public void mostrarUsuarios(){
        if(this.usuarios.isEmpty()){
            System.out.println("no hay usuarios registrados");
            return;
        }
        
        for(Usuario usuario : usuarios){
            usuario.mostrarInformacion();
            System.out.println("--------------");
        }
    }
    
    
    //eliminar usuarios por su id 
    public void eliminarUsuario(int idUsuario){
        Usuario usuario = buscarUsuario(idUsuario);
        if(usuario != null){
            usuarios.remove(usuario);
            System.out.println("usuario eliminado correctamente");
            
        }else{
            System.out.println("usuario no encontrado");
        }
    }
    
    public void consultarUsuario(int id){
        Usuario usuario = buscarUsuario(id);
        System.out.println();
        if(usuario != null){
            usuario.mostrarInformacion();
        }else{
            System.out.println("usuario no encontrado");
        }
    }
    
}
