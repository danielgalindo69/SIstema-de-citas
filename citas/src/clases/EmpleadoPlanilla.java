package clases;

import javax.swing.*;

public class EmpleadoPlanilla extends Empleado{

    private double salariomensual;
    private double porcentajeAdicionalPorhora;

    public EmpleadoPlanilla(double salariomensual,double porcentajeAdicionalPorhora ,String codigoEmpleado, int numeroHorasExtra, String area, String cargo, String numeroDNI, String nombre, String apellido, String fechanacimiento) {
        super(codigoEmpleado, numeroHorasExtra, area, cargo, numeroDNI, nombre, apellido, fechanacimiento);
        this.salariomensual = salariomensual;
        this.porcentajeAdicionalPorhora = porcentajeAdicionalPorhora;
    }

    public EmpleadoPlanilla() {
        super();
    }


    @Override
    public void registrarInformacion() {
        this.numeroDNI = JOptionPane.showInputDialog("ingrese su numero de DNI");
        this.nombre = JOptionPane.showInputDialog("ingrese su nombre:");
        this.apellido = JOptionPane.showInputDialog("ingrese su apellido");
        this.codigoEmpleado = JOptionPane.showInputDialog("ingrese su codigo de empleado:");
        this.cargo = JOptionPane.showInputDialog("ingrese su cargo:");
        this.porcentajeAdicionalPorhora = Double.parseDouble(JOptionPane.showInputDialog("ingrese su porcentaje de horas q trabajo, o no c"));
        this.salariomensual = Double.parseDouble(JOptionPane.showInputDialog("ingrese su salario mensual"));


    }

    @Override
    public void mostrarInformacion() {
        System.out.println("su numero de DNI es: "+numeroDNI);
        System.out.println("su nombre: "+nombre);
        System.out.println("su apellido: "+apellido);
        System.out.println("su codigo de empleado es: "+codigoEmpleado);
        System.out.println("su cargo es: "+cargo);
        System.out.println("su porcentaje adicional por hora es: "+porcentajeAdicionalPorhora);
        System.out.println("su salario mensual es: "+salariomensual);
    }


}
