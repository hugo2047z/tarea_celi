/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author hugo
 */
public class Principal {
    public static void main(String args[]){
        
        Scanner scanner = new Scanner(System.in);
        
        Libro libro1 = new Libro();
        //Libro libro2 = new Libro();
        
        Usuario usuario1 = new Usuario();
        //Usuario usuario2 = new Usuario();

        
        System.out.println("Ingresa los siguientes datos del usuario 1");
        System.out.println("ID Usuario: ");
        usuario1.setIdUsuario(scanner.nextInt());
        scanner.nextLine();
        
        System.out.println("Nombre: ");
        usuario1.setNombre(scanner.nextLine());
        
        System.out.println("Apellidos: ");
        usuario1.setApellido(scanner.nextLine());
        
        System.out.println("Correo: ");
        usuario1.setCorreo(scanner.nextLine());
        
        System.out.println("Teléfono : ");
        usuario1.setTelefono(scanner.nextLong());
        scanner.nextLine();
        
        System.out.println("Direccion: ");
        usuario1.setDireccion(scanner.nextLine());
        
        
        System.out.println("Ingresa los siguientes datos del usuario 2");
        System.out.println("ID Usuario: ");
        int idusu2 = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("Nombre: ");
        String nombreu2 = scanner.nextLine();
        
        System.out.println("Apellidos: ");
        String apellidou2 = scanner.nextLine();
        
        System.out.println("Correo: ");
        String correou2 = scanner.nextLine();
        
        System.out.println("Teléfono : ");
        long telefonou2 = scanner.nextLong();
        scanner.nextLine();
        
        System.out.println("Direccion: ");
        String direccionu2 = scanner.nextLine();

        Usuario usuario2 = new Usuario(idusu2,nombreu2,apellidou2,correou2,telefonou2,direccionu2);
        
        //libro
        System.out.println("ingrese los siguintes datos del libro 1");
        System.out.println("ID libro: ");
        libro1.setIdlibro(scanner.nextInt());
        scanner.nextLine();
        
        System.out.println("Titulo: ");
        libro1.setTitulo(scanner.nextLine());
        
        System.out.println("Autor: ");
        libro1.setAutor(scanner.nextLine());
        
        System.out.println("Editorial: ");
        libro1.setEditorial(scanner.nextLine());
        
        System.out.println("Año de publicacion : ");
        libro1.setAnioPublicacion(scanner.nextInt());
        scanner.nextLine();
        
        System.out.println("Categoria: ");
        libro1.setCategoria(scanner.nextLine());
        
        System.out.println("Disponibilidad: (true para señalar que está disponible--false para señalar lo contrario");
        libro1.setDisponible(scanner.nextBoolean());
        
        
        
        System.out.println("ingrese los siguintes datos del libro 2");
        System.out.println("ID libro: ");
        int idl2 = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("Titulo: ");
        String titulol2 = scanner.nextLine();
        
        System.out.println("Autor: ");
        String autorl2 = scanner.nextLine();

        System.out.println("Editorial: ");
        String editoriall2 = scanner.nextLine();
        
        System.out.println("Año de publicacion : ");
        int aniol2 = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("Categoria: ");
        String categorial2 = scanner.nextLine();
        
        System.out.println("Disponibilidad: (true para señalar que está disponible--false para señalar lo contrario");
        boolean disponiblel2 = scanner.nextBoolean();
        
        
        Libro libro2 = new Libro(idl2,titulol2,autorl2,editoriall2,aniol2,categorial2,disponiblel2);
        
        usuario1.mostrarInformacion();
        usuario2.mostrarInformacion();
        libro1.mostrarInformacion();
        libro2.mostrarInformacion();
        
        List <Libro> libros = new ArrayList <>();
        libros.add(libro1);
        libros.add(libro2);
        
        List <Usuario> usuarios = new ArrayList <>();
        usuarios.add(usuario1);
        usuarios.add(usuario2);
        
        //2. consultar la cantidad de elementos 
        //tamaño de las listas libros y usuarios
        System.out.println("total de libros: "+libros.size());
        System.out.println("total de usuarios: "+usuarios.size());
        
        //3. Obtener un elemento por su posicion
        Libro libroEncontrado = libros.get(0);
        libroEncontrado.mostrarInformacion();
        
        //4. recorrer todos lo s elementos
        for(Libro libro : libros){
            libro.mostrarInformacion();
            System.out.println("-----------");
        }
        
        //5. eliminar un elemento 
        libros.remove(libro1);
        
        //6. verificar si la lista está vacía 
        //para eso nos ayudamos de isEmpty
        System.out.println("¿está vacia? "+ libros.isEmpty());
        
        //consultar cantidad después de eliminar 
        System.out.println("total de libros " + libros.size());
        
        
        Biblioteca biblioteca = new Biblioteca();
        
        int opcion;
        int idLibro;
        int idUsuario;
        do{
            //mostrar menu
            System.out.println("-----SISTEMA DE BIBLIOTECA-----");
            System.out.println("-----LIBROS-----");
            System.out.println("1. agregar libro ");
            System.out.println("2. mostrar todos los libros ");
            System.out.println("3. mostrar libros disponibles ");
            System.out.println("4. consultar libro por su id ");
            System.out.println("5. eliminar libro ");
            System.out.println("6. agregar usuario");
            System.out.println("7. mostrar todos los usuarios");
            System.out.println("8. consultar usuario por su id ");
            System.out.println("0. para salir ");
            
            System.out.println("");
            //System.out.println("-----USUARIOS-----");
            opcion = scanner.nextInt();
            switch (opcion){
                
                case 1:
                    biblioteca.agregarLibro(new Libro(1,"cien años de soledad", "gabriel gacia marquez", "san pedro", 1999,"terror",true));
                    break;
                case 2: 
                    biblioteca.mostrarLibros();
                    break;
                case 3:
                    biblioteca.mostrarLibriosDisponibles();
                    break;
                case 4:
                    System.out.println("ingrese el id del libro a consultar ");
                    idLibro = scanner.nextInt();
                    biblioteca.consultarLibro(idLibro);
                    break;
                case 5:
                    System.out.println("escribe el id del libro ");
                    idLibro = scanner.nextInt();
                    biblioteca.eliminarLibro(idLibro);
                    break;
                case 6: 
                    biblioteca.agregarUsuario(new Usuario(1,"Hugo","Mendez","hgmendez",2348,"Ixtlan"));
                    break;
                case 7:
                    biblioteca.mostrarUsuarios();
                    break;
                case 8:
                    System.out.println("escribe el id del Usuario ");
                    idUsuario = scanner.nextInt();
                    biblioteca.eliminarUsuario(idUsuario);
                    break;     
                case 0:
                    System.out.println("gracias por usar el sistema de biblioteca, hatsa pronto ");
                    break;
  
                default:
                    System.out.println("opcion no valida, intente de nuevo "); 
            }  
            if(opcion != 0){
                System.out.println();
                System.out.println("presione ENTER para continuear ");
                scanner.nextLine();
            }
            
        }while(opcion!=0);
        
    }
}
