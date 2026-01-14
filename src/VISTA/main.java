package VISTA;

import MODELO.Paciente;

public class main {

    public static void main(String[] args) {

        funcionesPaciente vista = new funcionesPaciente();

        Paciente p1 = null;
        Paciente p2 = null;
        Paciente p3 = null;
        Paciente p4 = null;

        vista.menu_general(p1, p2, p3, p4);
    }
}
