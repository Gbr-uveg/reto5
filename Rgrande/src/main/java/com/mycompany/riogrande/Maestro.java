package com.mycompany.riogrande;

//@ Autor Gabriel Rivera Rodón
public class Maestro extends Usuario implements Imprimible {

    public Maestro(int id, String nombre, String apellido, String correoElectronico) {
        super(id, nombre, apellido, correoElectronico);

    }

    public void imprimirEncabezado() {
        System.out.println("\n");
        System.out.println("=======================");
        System.out.println("** DATOS DEL MAESTRO **");
        System.out.println("=======================");
    }

    @Override
    public void imprimirPerfil() {
        imprimirDatosBasicos();
    }
}
