package com.mycompany.riogrande;

//@ Autor Gabriel Rivera Rodón


//  Prueba para R5


public class Main {

    public static void main(String[] args) {

        /*
        ---------------------
            PRUEBA MAESTRO
        ---------------------
         */
        Maestro profePoo = new Maestro(1, "Yosafat Jetsemani", "Samano", "yosamano@uveg.edu.mx");
        profePoo.imprimirEncabezado();
        profePoo.imprimirPerfil();
        
        

        /*
        ---------------------
            PRUEBA ALUMNO
        ---------------------
         */
        Alumno alu1 = new Alumno (4, "Gabriel", "Rivera", "25027141@es.uveg.edu.mx");
        alu1.guardarCalificacion(10);
        alu1.imprimirEncabezado();
        alu1.imprimirPerfil();
        alu1.mostrarCalificaciones();
        
        
        
         /*
        ---------------------
            PRUEBA TUTOR
        ---------------------
         */
         Tutor tutA = new Tutor (6, "Beatriz", "Correa", "becorrea@uveg.edu.mx", alu1);
         tutA.imprimirEncabezado();
         tutA.imprimirPerfil();
         tutA.datosAlumno();
         
         
    }

}
