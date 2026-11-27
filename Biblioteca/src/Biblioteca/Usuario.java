/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

/**
 *
 * @author hugo
 */
public class Usuario {
    private int idUsuario;
    private String nombre;
    private String apellido;
    private String correo;
    private long telefono;
    private String direccion;
    
    public Usuario(){
        
        this.idUsuario = 0;
        this.nombre = "Sin nombre";
        this.apellido = "Sin apellido";
        this.correo = "Sin correo";
        this.telefono = 0;
        this.direccion = "Sin direccion";
    }
    
    public Usuario(int idUsuario, String nombre, String apellido, String correo, long telefono, String direccion){
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
    }
    
    public int getIdUsuario(){
        return idUsuario;
    }
    public void setIdUsuario(int idUsuario){
        this.idUsuario = idUsuario;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public String getCorreo(){
        return correo;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
    public long getTelefono(){
        return telefono;
    }
    public void setTelefono(long telefono){
        this.telefono = telefono;
    }
    public String getDireccion(){
        return direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    
    public void mostrarInformacion(){
        System.out.println("");
        System.out.println("ID Usuario: "+ idUsuario);
        System.out.println("Nombre: "+ nombre);
        System.out.println("Apellidos: "+ apellido);
        System.out.println("Correo: "+ correo);
        System.out.println("Teléfono : "+ telefono);
        System.out.println("Direccion: "+ direccion);
        System.out.println("------------------------");
    }
    
    public void actualizarCorreo(String nuevo_correo){
        this.correo = nuevo_correo;
    }
    
    public void actualizarTelefono(long nuevo_telefono){
        this.telefono = nuevo_telefono;  
    }
    
}
