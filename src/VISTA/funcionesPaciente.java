package VISTA;

import MODELO.Paciente;
import CONTROLADOR.validacionEnteros;
import java.util.Scanner;

public class funcionesPaciente {

    validacionEnteros vr = new validacionEnteros();

    private Paciente menu_Registrar(Paciente p1, Paciente p2, Paciente p3, Paciente p4) {

        System.out.println("Ingrese su nombre");
        String nombre = new Scanner(System.in).next();

        String id = "";
        boolean boleanito = false;

        while (!boleanito) {
            try {
                System.out.println("Ingrese el numero de documento");
                id = new Scanner(System.in).next();
                boleanito = true;
            } catch (Exception e) {
                System.out.println("Error, solo se aceptan numeros enteros");
            }
        }

        int edad = -1;
        while (edad <= 0) {
            try {
                System.out.println("Ingrese la edad");
                edad = new Scanner(System.in).nextInt();

                if (edad <= 0) {
                    System.out.println("Error, la edad debe ser mayor que 0");
                }

            } catch (Exception e) {
                System.out.println("Error, solo se aceptan numeros enteros");
            }
        }

        System.out.println("Ingrese el motivo de la consulta");
        String motivo = new Scanner(System.in).next();

        System.out.println("Ingrese los telefonos separados por coma");
        String telefono = new Scanner(System.in).next();

        Paciente nuevo = new Paciente(nombre, edad, motivo, id, telefono, "REGISTRADO");
        nuevo.tipoPaciente();
        return nuevo;
    }

    public void menu_general(Paciente p1, Paciente p2, Paciente p3, Paciente p4) {

        int op = 0;

        do {
            op = vr.validacionEnteroSwitch(
                    "***************************\nOPCIONES\n1= Registrar \n2= Consultar\n3= Atender\n4= Salir",
                    1,
                    4
            );

            switch (op) {

                case 1 -> {
                    Paciente nuevo = menu_Registrar(p1, p2, p3, p4);

                    if (p1 == null) {
                        p1 = nuevo;
                        System.out.println("Paciente registrado en cupo 1");
                    } else if (p2 == null) {
                        p2 = nuevo;
                        System.out.println("Paciente registrado en cupo 2");
                    } else if (p3 == null) {
                        p3 = nuevo;
                        System.out.println("Paciente registrado en cupo 3");
                    } else if (p4 == null) {
                        p4 = nuevo;
                        System.out.println("Paciente registrado en cupo 4");
                    } else {
                        System.out.println("No hay cupos disponibles");
                    }
                }

                case 2 -> {
                    boolean hay = false;

                    if (p1 != null && p1.getEstado().equals("REGISTRADO")) {
                        mostrarHistorial(p1);
                        hay = true;
                    }
                    if (p2 != null && p2.getEstado().equals("REGISTRADO")) {
                        mostrarHistorial(p2);
                        hay = true;
                    }
                    if (p3 != null && p3.getEstado().equals("REGISTRADO")) {
                        mostrarHistorial(p3);
                        hay = true;
                    }
                    if (p4 != null && p4.getEstado().equals("REGISTRADO")) {
                        mostrarHistorial(p4);
                        hay = true;
                    }

                    if (!hay) {
                        System.out.println("No hay pacientes registrados");
                    }
                }

                case 3 -> {

                    System.out.println("MENU ATENCION DE PACIENTES");

                    if (p1 != null && p1.getEstado().equals("REGISTRADO")) {
                        p1.setEstado("ATENDIDO");
                        System.out.println("Paciente 1 atendido");
                        mostrarHistorial(p1);

                    } else if (p2 != null && p2.getEstado().equals("REGISTRADO")) {
                        p2.setEstado("ATENDIDO");
                        System.out.println("Paciente 2 atendido");
                        mostrarHistorial(p2);

                    } else if (p3 != null && p3.getEstado().equals("REGISTRADO")) {
                        p3.setEstado("ATENDIDO");
                        System.out.println("Paciente 3 atendido");
                        mostrarHistorial(p3);

                    } else if (p4 != null && p4.getEstado().equals("REGISTRADO")) {
                        p4.setEstado("ATENDIDO");
                        System.out.println("Paciente 4 atendido");
                        mostrarHistorial(p4);

                    } else {
                        System.out.println("No hay pacientes registrados para atender");
                    }
                }

                case 4 ->
                    System.out.println("Saliendo del hospital");
            }

        } while (op != 4);
    }

    public void mostrarHistorial(Paciente p) {
        System.out.println("Nombre: " + p.getNombre());
        System.out.println("Documento: " + p.getId());
        System.out.println("Edad: " + p.getEdad());
        System.out.println("Tipo: " + p.getTipoPaciente());
        System.out.println("Estado: " + p.getEstado());
        System.out.println("Motivo: " + p.getDescripcion());
        System.out.println("Telefonos: " + p.getTelefono());

        String[] telefonos = p.getTelefono().split(",");
        for (int i = 0; i < telefonos.length; i++) {
            System.out.println("Telefono " + (i + 1) + ": " + telefonos[i]);
        }
    }

}
