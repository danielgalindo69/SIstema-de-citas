package clases;

import javax.management.monitor.StringMonitor;

abstract public class Persona {

    protected String numeroDNI;
    protected  String nombre;
    protected  String apellido;
    protected String fechanacimiento;

    public Persona(String numeroDNI, String nombre,String apellido,String fechanacimiento){
        this.numeroDNI = numeroDNI;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechanacimiento = fechanacimiento;
    }

    public Persona() {

    }

    public abstract void registrarInformacion();

    public abstract void mostrarInformacion();

}
