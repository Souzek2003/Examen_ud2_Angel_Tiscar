package org.example;

import java.util.Scanner;

public class PagaBronca {

    static void main() {

        int puntosbronca = 50;
        int multi = 0;
        boolean control = true;
        int contador = 1;
        int suma = 0;

        Scanner teclado = new Scanner(System.in);
        do {
            System.out.println("***BIENVENIDO A LA APP DE BRONCAS***");
            System.out.println("-------------------------------------------");
            System.out.println("Datos de la bronca " + contador);
            System.out.println("Selecciona la persona encargada de la bronca:");
            System.out.println("[-]. Profes");
            System.out.println("[-]. Padre");
            System.out.println("[-]. Madre");
            System.out.println("[-]. Monitor (extraescolares)");
            System.out.println("[-]. Suegra");
            System.out.println("Otros");
            System.out.println("-------------------------------------------");
            System.out.println("Elige una opción: ");
            String opcion = teclado.next();

            switch (opcion.toLowerCase()){
                case "profes":
                    multi = (puntosbronca * 10);
                    System.out.println("Nivel de la bronca " + contador + ": " + multi);
                    suma = (multi+suma);
                    break;
                case "padre":
                    multi = (puntosbronca * 100);
                    System.out.println("Nivel de la bronca " + contador + ": " + multi);
                    suma = (multi+suma);
                    break;
                case "madre":
                    multi = (puntosbronca * 100);
                    System.out.println("Nivel de la bronca " + contador + ": " + multi);
                    suma = (multi+suma);
                    break;
                case "monitor", "monitor (extraescolares)":
                    multi = (puntosbronca * 5);
                    System.out.println("Nivel de la bronca " + contador + ": " + multi);
                    suma = (multi+suma);
                    break;
                case "suegra":
                    multi = (puntosbronca * 1000);
                    System.out.println("Nivel de la bronca " + contador + ": " + multi);
                    suma = (multi+suma);
                    break;
                default:
                    System.out.println("inválido");
            }

            System.out.println("¿Quieres añadir otra bronca? (S/N)");
            String sino = teclado.next();
            if (sino.equalsIgnoreCase("n")){
                control = false;
            }else{
                contador++;
            }
        }while (control);

        System.out.println("-------------------------------------------");
        System.out.println("Resultados semanales: ");
        System.out.println("-------------------------------------------");
        System.out.println("Puntuación total: " + suma);
        if (suma >= 110000){
            System.out.println("ESTA SEMANA SIN PAGA");
        }else{
            if (suma >10000 && suma <=100000){
                System.out.println("ESTA SEMANA MEDIA PAGA");
            }else{
                if (suma <10000){
                    System.out.println("ESTA SEMANA TE LIBRAS");
                }
            }
        }
    }
}
