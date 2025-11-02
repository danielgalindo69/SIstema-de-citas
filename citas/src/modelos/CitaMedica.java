package modelos;

import clases.Medico;
import clases.Paciente;

public class CitaMedica {
    private Paciente paciente;
    private Medico medico;
    private String fecha;
    private String hora;
    private String servicio;

    public CitaMedica(Paciente paciente, Medico medico, String fecha, String hora, String servicio) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
        this.servicio = servicio;
    }

    public void mostrarCita() {
        System.out.println("Paciente: " + paciente.getNombre() + " " + paciente.getApellido());
        System.out.println("Médico: " + medico.getNombre() + " " + medico.getApellido());
        System.out.println("Servicio: " + servicio);
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
    }
}
