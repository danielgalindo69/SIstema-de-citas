package clases;

import javax.swing.*;

public class Medico extends EmpleadoPlanilla{

    private String especialidad;
    private int numerodeconsultorio;
    private String nombre;
    private String apellido;

    public Medico( int numerodeconsultorio,String especialidad,double salariomensual, double porcentajeAdicionalPorhora, String codigoEmpleado, int numeroHorasExtra, String area, String cargo, String numeroDNI, String nombre, String apellido, String fechanacimiento) {
        super(salariomensual, porcentajeAdicionalPorhora, codigoEmpleado, numeroHorasExtra, area, cargo, numeroDNI, nombre, apellido, fechanacimiento);
        this.especialidad = especialidad;
        this.numerodeconsultorio = numerodeconsultorio;
    }

    public Medico() {

    }


    public void mostrarInformacion(){
       this.especialidad = JOptionPane.showInputDialog("ingrese su especialidad: ");
       this.numerodeconsultorio = Integer.parseInt(JOptionPane.showInputDialog("ingrese el numero de su consultorio"));
        this.nombre = JOptionPane.showInputDialog("ingrese su nombre:");
        this.apellido = JOptionPane.showInputDialog("ingrese su apellido");
        this.codigoEmpleado = JOptionPane.showInputDialog("ingrese su codigo de empleado:");
        this.cargo = JOptionPane.showInputDialog("ingrese su cargo:");
    }



    public void registrarInformacion(){
        System.out.println("su especialidad es: "+especialidad);
        System.out.println("su numero de consultorio es: "+numerodeconsultorio);
        System.out.println("su numero de DNI es: "+numeroDNI);
        System.out.println("su nombre: "+nombre);
        System.out.println("su apellido: "+apellido);
        System.out.println("su codigo de empleado es: "+codigoEmpleado);
        System.out.println("su cargo es: "+cargo);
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

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getNumerodeconsultorio() {
        return numerodeconsultorio;
    }

    public void setNumerodeconsultorio(int numerodeconsultorio) {
        this.numerodeconsultorio = numerodeconsultorio;
    }
}
