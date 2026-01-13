/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VISTA;

/**
 *
 * @author STIVEN MARTINEZ VILLAMIZAR
 */

import CONTROLADOR.menuGeneral;
import CONTROLADOR.FuncionesPaciente;
import java.util.Scanner;

import MODELO.Paciente;


public class main {

    public static void main(String[] args) {

        
        Paciente p1 = null;
        Paciente p2 = null;
        Paciente p3 = null;
        Paciente p4 = null;
        menuGeneral mm= new menugeneral;
        mm.menuGeneral(p1,p2,p3,p4);
        FuncionesPaciente.menu(p1, p2, p3, p4);
    }
}




