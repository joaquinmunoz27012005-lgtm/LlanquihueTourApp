package model;

public class Guia extends Persona {
    private String especialidad;

    public Guia(String nombre, Rut rut, Direccion direccion, String especialidad) {
        super(nombre, rut, direccion);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public void registrar() {
        System.out.println("[OK] Guia registrado: " + getNombre());
    }

    @Override
    public String toString() {
        return "Guia -> " + super.toString() + " | Especialidad: " + especialidad;
    }
}