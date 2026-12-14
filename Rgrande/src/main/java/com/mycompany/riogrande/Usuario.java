
package com.mycompany.riogrande;

//@ Autor Gabriel Rivera Rodón
       
 
abstract class Usuario {

    private int id;
    private String nombre;
    private String apellido;
    private String correoElectronico;
    
   
    protected void imprimirDatosBasicos(){
      
            System.out.println("ID: " + id);
            System.out.println("Nombre: "+ nombre);
            System.out.println("Apellido: " + apellido);
            System.out.println("Correo Electrónico: " + correoElectronico);
        
    }
    
    
    public Usuario(int id, String nombre, String apellido, String correoElectronico) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correoElectronico = correoElectronico;
    }
}
    interface Imprimible {
       void imprimirPerfil();
    
    }
   
