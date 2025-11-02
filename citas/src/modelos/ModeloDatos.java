package modelos;

import clases.*;
import modelos.CitaMedica;
import java.util.ArrayList;

public class ModeloDatos {

    private ArrayList<Paciente> listaPacientes;
    private ArrayList<EmpleadoPlanilla> listaEmpleadosPlanilla;
    private ArrayList<EmpleadoEventual> listaEmpleadosEventuales;
    private ArrayList<Medico> listaMedicos;
    private ArrayList<CitaMedica> listaCitas;

    public ModeloDatos() {
        listaPacientes = new ArrayList<>();
        listaEmpleadosPlanilla = new ArrayList<>();
        listaEmpleadosEventuales = new ArrayList<>();
        listaMedicos = new ArrayList<>();
        listaCitas = new ArrayList<>();
    }


    public void registrarPaciente(Paciente paciente) {

        listaPacientes.add(paciente);
    }

    public void registrarEmpleadoPlanilla(EmpleadoPlanilla empleado) {
        listaEmpleadosPlanilla.add(empleado);
    }

    public void registrarEmpleadoEventual(EmpleadoEventual empleado) {
        listaEmpleadosEventuales.add(empleado);
    }

    public void registrarMedico(Medico medico) {
        listaMedicos.add(medico);
    }

    public void registrarCita(CitaMedica cita) {
        listaCitas.add(cita);
    }


    public ArrayList<Paciente> getListaPacientes() {
        return listaPacientes;
    }

    public ArrayList<EmpleadoPlanilla> getListaEmpleadosPlanilla() {
        return listaEmpleadosPlanilla;
    }

    public ArrayList<EmpleadoEventual> getListaEmpleadosEventuales() {
        return listaEmpleadosEventuales;
    }

    public ArrayList<Medico> getListaMedicos() {
        return listaMedicos;
    }

    public ArrayList<CitaMedica> getListaCitas() {
        return listaCitas;
    }


    public void mostrarPacientes() {
        System.out.println("--Lista de pacientes--");
        if (listaPacientes.isEmpty()) System.out.println("no hay pacientes registrados");
        for (Paciente p : listaPacientes) {
            p.mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarMedicos() {
        System.out.println("--Lista de medicos--");
        if (listaMedicos.isEmpty()) System.out.println("no hay médicos registrados");
        for (Medico m : listaMedicos) {
            m.mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarEmpleados() {
        System.out.println("--Lista empleados por planilla--");
        for (EmpleadoPlanilla ep : listaEmpleadosPlanilla) {
            ep.mostrarInformacion();
            System.out.println();
        }

        System.out.println("--lista empleados eventuales--");
        for (EmpleadoEventual ee : listaEmpleadosEventuales) {
            ee.mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarCitas() {
        System.out.println("--lista de citas medicas");
        if (listaCitas.isEmpty()) System.out.println("no hay citas registradas");
        for (CitaMedica c : listaCitas) {
            c.mostrarCita();
            System.out.println();

        }
    }
}
