package clases;

import javax.swing.*;

public class EmpleadoEventual extends  Empleado{

    private double honorariosporhora;
    private String fechaTerminodecontrato;


    public EmpleadoEventual(String  fechaTerminodecontrato,double honorariosporhora,String codigoEmpleado, int numeroHorasExtra, String area, String cargo, String numeroDNI, String nombre, String apellido, String fechanacimiento) {
        super(codigoEmpleado, numeroHorasExtra, area, cargo, numeroDNI, nombre, apellido, fechanacimiento);
        this.honorariosporhora = honorariosporhora;
        this.fechaTerminodecontrato = fechaTerminodecontrato;
    }

    public EmpleadoEventual() {

    }

    @Override
    public void registrarInformacion() {
        this.honorariosporhora = Double.parseDouble(JOptionPane.showInputDialog("ingrese sus honorarios por hora:"));
        this.fechaTerminodecontrato = JOptionPane.showInputDialog("ingrese su fecha de termino de contrato");
        this.numeroDNI = JOptionPane.showInputDialog("ingrese su numero de DNI");
        this.nombre = JOptionPane.showInputDialog("ingrese su nombre:");
        this.apellido = JOptionPane.showInputDialog("ingrese su apellido");
        this.codigoEmpleado = JOptionPane.showInputDialog("ingrese su codigo de empleado:");
        this.cargo = JOptionPane.showInputDialog("ingrese su cargo:");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("sus honorarios por hora son:" +honorariosporhora);
        System.out.println("fu fecha de termino de contrato es: "+fechaTerminodecontrato);
        System.out.println("su numero de DNI es: "+numeroDNI);
        System.out.println("su nombre: "+nombre);
        System.out.println("su apellido: "+apellido);
        System.out.println("su codigo de empleado es: "+codigoEmpleado);
        System.out.println("su cargo es: "+cargo);
    }
}
