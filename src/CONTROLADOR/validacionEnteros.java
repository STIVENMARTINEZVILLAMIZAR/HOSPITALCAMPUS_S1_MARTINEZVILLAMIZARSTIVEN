package CONTROLADOR;

import java.util.Scanner;

public class validacionEnteros {

    public int validacionEnteroSwitch(String mensaje, int minimo, int maximo) {

        int op = 0;  

        try {
            System.out.println(mensaje);
            op = new Scanner(System.in).nextInt();
            while (op < minimo || op > maximo) {
                System.out.println("Error, opcion invalida");
                op = new Scanner(System.in).nextInt();
            }

        } catch (Exception e) {
            System.out.println("Error, solo se aceptan numeros enteros");
        }

        return op;
    }
    
    public int validacionEnteros(String mensaje) {
        int op =0;
        try {
            System.out.println(mensaje);
            op = new Scanner(System.in).nextInt();
        } catch (Exception e) {
            System.out.println("Error, solo se aceptan numeros enteros");
           
        }
         return op;
    }

}


