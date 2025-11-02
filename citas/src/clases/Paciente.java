package clases;

import javax.swing.*;
import java.util.ArrayList;

public class Paciente extends Persona {

    private String numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private String nombre;
    private String apellido;
    private String DNI;
    private ArrayList<String> medicamentos = new ArrayList<>();

    public Paciente(String DNI,String numeroHistoriaClinica, String sexo, String grupoSanguineo, String numeroDNI, String nombre, String apellido, String fechanacimiento) {
        super(numeroDNI, nombre, apellido, fechanacimiento);
        this.numeroHistoriaClinica = numeroHistoriaClinica;
        this.sexo = sexo;
        this.DNI = DNI;
        this.grupoSanguineo = grupoSanguineo;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public Paciente() {
        super();
    }

    @Override
    public void registrarInformacion() {
        this.numeroDNI = JOptionPane.showInputDialog("ingrese su numero de DNI");
        this.numeroHistoriaClinica = JOptionPane.showInputDialog("Ingrese su número de historia clínica:");
        this.sexo = JOptionPane.showInputDialog("Ingrese su sexo:");
        this.grupoSanguineo = JOptionPane.showInputDialog("Ingrese su grupo sanguíneo:");
        this.nombre = JOptionPane.showInputDialog("Ingrese su nombre:");
        this.apellido = JOptionPane.showInputDialog("Ingrese su apellido:");
    }

    public void mostrarInformacion() {
        System.out.println("numero de historia clínica: " + numeroHistoriaClinica);
        System.out.println("sexo: " + sexo);
        System.out.println("grupo sanguineo: " + grupoSanguineo);
        System.out.println("nombre: " + nombre);
        System.out.println("apellido: " + apellido);

        if (medicamentos.isEmpty()) {
            System.out.println("no se registraron medicamentos");
        } else {
            System.out.println("usted es alergico a :");
            for (String medicamento : medicamentos) {
                System.out.println("- " + medicamento);
            }
        }
    }

    public void registrarMedicamento() {
        String respuesta;

        do {
            respuesta = JOptionPane.showInputDialog("¿Es alérgico a algún medicamento? (si/no)");

            if (respuesta.equalsIgnoreCase("si")) {
                String medicamento = JOptionPane.showInputDialog("Ingrese el medicamento al que es alérgico:");
                if (medicamento != null && !medicamento.isEmpty()) {
                    medicamentos.add(medicamento.trim());
                }

                respuesta = JOptionPane.showInputDialog("¿Desea ingresar otro medicamento? (si/no)");
            } else {
                respuesta = "no";
            }

        } while (respuesta.equalsIgnoreCase("si"));
    }

    public String getNumeroHistoriaClinica() {
        return numeroHistoriaClinica;
    }

    public void setNumeroHistoriaClinica(String numeroHistoriaClinica) {
        this.numeroHistoriaClinica = numeroHistoriaClinica;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public ArrayList<String> getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(ArrayList<String> medicamentos) {
        this.medicamentos = medicamentos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }
}