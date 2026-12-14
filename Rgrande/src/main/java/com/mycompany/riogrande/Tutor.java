package com.mycompany.riogrande;

//@ Autor Gabriel Rivera Rodón
class Tutor extends Usuario implements Imprimible {

    private Alumno alumno;

    public Tutor(int id, String nombre, String apellido, String correoElectronico, Alumno alumno) {
        super(id, nombre, apellido, correoElectronico);
        this.alumno = alumno;
    }

    public void imprimirEncabezado() {
        System.out.println("\n \n");
        System.out.println("=======================");
        System.out.println(" ** DATOS DEL TUTOR  **");
        System.out.println("=======================");
    }

    @Override
    public void imprimirPerfil() {
        imprimirDatosBasicos();
    }

    public void datosAlumno() {
        System.out.println("\n**Alumno**");
        alumno.imprimirPerfil();
        alumno.mostrarCalificaciones();

    }

}
