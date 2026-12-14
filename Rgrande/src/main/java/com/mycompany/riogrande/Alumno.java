package com.mycompany.riogrande;

//@ Autor Gabriel Rivera Rodón
public class Alumno extends Usuario implements Imprimible {

    private double calificacion;

    public Alumno(int id, String nombre, String apellido, String correoElectronico) {
        super(id, nombre, apellido, correoElectronico);
    }

    public void imprimirEncabezado() {
        System.out.println("\n \n");
        System.out.println("======================");
        System.out.println("** DATOS DEL ALUMNO **");
        System.out.println("======================");
    }

    @Override
    public void imprimirPerfil() {
        imprimirDatosBasicos();
    }

    public void mostrarCalificaciones() {
        System.out.println("Calificación: " + calificacion);
    }

    /*
    En la actividad no está indicado quien asignara la calificación
    solo dice que alumno debera tener el método guardarCalificacion(calificacion)
    le iba a asignar a Maestro la responsabilidad de calificar, pero,
    por tiempo ya no lo hice y tampoco aparece en los requisitos de Maestro
     */

    public void guardarCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }
}
