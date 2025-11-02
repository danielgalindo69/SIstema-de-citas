package procesos;

import clases.*;
import modelos.*;
import javax.swing.JOptionPane;

public class Procesos {

    ModeloDatos datos = new ModeloDatos();

    public void ejecutarMenuPrincipal() {


        try {

            int opcion = 0;

            do {
                String menu = "--SISTEMA HOSPITALARIO--\n";
                System.out.println("1 .registrar datos");
                System.out.println("2.mostrar datos");
                System.out.println("3 .registrar cita medica");
                System.out.println("4.mostrar citas medicas");
                System.out.println("5 .salir");

                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

                switch (opcion) {
                    case 1:
                        menuRegistro();
                        break;

                    case 2:
                        menuMostrar();
                        break;

                    case 3:
                        registrarCitaMedica();
                        break;

                    case 4:
                        datos.mostrarCitas();
                        break;

                    case 5:
                        JOptionPane.showMessageDialog(null, "saliendo ");
                        break;


                    default:
                        JOptionPane.showMessageDialog(null, "opcion invalida");
                        break;
                }

            } while (opcion != 5);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"ingrese un numero correcto porfavor o no c q dañaste no me se los errores");
        }
    }

    private void menuRegistro() {

        try {


        int opcion;
        String menu = "--REGISTRO--\n";
            System.out.println("1. registrar paciente");
            System.out.println("2.registrar empleado por planilla");
            System.out.println("3. registrar empleado eventual");
            System.out.println("4. registrar medico");
            System.out.println("5. volver");

        opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

        switch (opcion) {
            case 1:
                Paciente p = new Paciente();
                p.registrarInformacion();
                datos.registrarPaciente(p);
                break;

            case 2:
                EmpleadoPlanilla ep = new EmpleadoPlanilla();
                ep.registrarInformacion();
                datos.registrarEmpleadoPlanilla(ep);
                break;

            case 3:
                EmpleadoEventual ee = new EmpleadoEventual();
                ee.registrarInformacion();
                datos.registrarEmpleadoEventual(ee);
                break;

            case 4:
                Medico m = new Medico();
                m.registrarInformacion();
                datos.registrarMedico(m);
                break;

            case 5:
                break;

            default:
                JOptionPane.showMessageDialog(null, "opcion invalida");
                break;
        }
       }catch (Exception e){
            System.out.println("ocurrio un error, o ingrese bien su numero");
        }
    }


    private void menuMostrar() {

        try {


            int opcion;
            String menu = "--MOSTRAR DATOS--\n";
            System.out.println("1. pacientes");
            System.out.println("2. empleados");
            System.out.println("3. medicos");

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {
                case 1:
                    datos.mostrarPacientes();
                    break;

                case 2:
                    datos.mostrarEmpleados();
                    break;

                case 3:
                    datos.mostrarMedicos();
                    break;

                case 4:
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida");
                    break;
            }
        }catch (Exception e){
            System.out.println("ingrese bien su numero");
        }
    }


    private void registrarCitaMedica() {

        try {


            if (datos.getListaPacientes().isEmpty() || datos.getListaMedicos().isEmpty()) {
                JOptionPane.showMessageDialog(null, "debe haber al menos un paciente y un medico registrados.");
                return;
            }

            String dni = JOptionPane.showInputDialog("ingrese dni del paciente:");
            Paciente paciente = null;

            for (Paciente p : datos.getListaPacientes()) {
                if (p.getDNI().equals(dni)) {
                    paciente = p;
                    break;
                }
            }

            if (paciente == null) {
                JOptionPane.showMessageDialog(null, "paciente no encontrado.");
                return;
            }

            String nombreMedico = JOptionPane.showInputDialog("ingrese nombre del medico:");
            Medico medico = null;

            for (Medico m : datos.getListaMedicos()) {
                if (m.getNombre().equalsIgnoreCase(nombreMedico)) {
                    medico = m;
                    break;
                }
            }

            if (medico == null) {
                JOptionPane.showMessageDialog(null, "medico no encontrado:");
                return;
            }

            String servicio = JOptionPane.showInputDialog("Ingrese servicio:");
            String fecha = JOptionPane.showInputDialog("Ingrese fecha:");
            String hora = JOptionPane.showInputDialog("Ingrese hora:");

            CitaMedica cita = new CitaMedica(paciente, medico, fecha, hora, servicio);
            datos.registrarCita(cita);
            JOptionPane.showMessageDialog(null, "cita registrada exitosamente.");
        }catch (Exception e){
            System.out.println("error al registrar cita");
        }
    }
}
