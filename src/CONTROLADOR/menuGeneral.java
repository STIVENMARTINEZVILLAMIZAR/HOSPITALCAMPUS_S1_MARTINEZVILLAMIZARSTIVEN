/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROLADOR;

/**
 *
 * @author STIVEN MARTINEZ VILLAMIZAR
 */

import CONTROLADOR.FuncionesPaciente;
import java.util.Scanner;

import MODELO.Paciente;

public class menuGeneral{
    FuncionesPacientes ve= new FuncionesPacientes();
    
    private void menu_regigistrar()
     
      System.out.printl(x:"ingrese su id");
      String id =new Scanner (System.in).nextLine();
      System.out.printl(x:"ingrese su nombre");
      String nombre =new Scanner (System.in).nextLine();
      System.out.printl(x:"ingrese su edad");
      Int edad =new Scanner (System.in).nextLine();
      System.out.printl(x:"ingrese su descripcion");
      String id =new Scanner (System.in).nextLine();
      System.out.printl(x:"ingrese su Telefono");
      String nombre =new Scanner (System.in).nextLine();
 
      
       p=new PACIENTE(nombre, documentos, telefenos, descripcion, id)     
            
         return p;   
            }



public class menu {

    public void menu(paciente p1, paciente p2, paciente p3, paciente p4) {
        int=0;
        
       do{
           int op=ve.FuncionesPacientes(mensaje: "***********************/nopciones/n1=REGISTAR/n2=CONSULTAR/n3=Atender/n4=Salir", minimo:1, maximo=4);
           switch (op){
               case 1:
                   if(p1=null){
                       p1=menu_registrar("REGISTRO DE PACIENTE 1");
                       
                   }else{
                       if(p2==null){
                       p2=menu_registrar( "REGISTRO DE PACIENTE 2");
                       }else{
                           if(p3==null){
                            p3=menu_registrar( "REGSITRO DE PACIENTE 3");   
                           }
                       }else{
                               if(p3==null){
                               p4=menu_resgitrar("REGSTRO DE PÁCIENTE 4");
                               }
                               }
                   }
            
                   break;
               case 2;
               
               case 3;
               
               case 4;
           }
       }while(op!=4)

    

    }
}




