package clases;

import java.lang.classfile.Attribute;

abstract public class Empleado extends Persona {

    protected String codigoEmpleado;
    protected int numeroHorasExtra;
    protected String area;
    protected String cargo;


    public Empleado(String codigoEmpleado, int numeroHorasExtra, String area, String cargo,String numeroDNI, String nombre, String apellido, String fechanacimiento) {
        super(numeroDNI, nombre, apellido, fechanacimiento);

        this.codigoEmpleado = codigoEmpleado;
        this.numeroHorasExtra = numeroHorasExtra;
        this.area = area;
        this.cargo = cargo;
    }

    public Empleado() {

    }
}
