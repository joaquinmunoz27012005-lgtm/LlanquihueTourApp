package model;

public class Tour extends ServicioTuristico implements Registrable {
    private String guia;
    private String telefono;

    public Tour(String nombre, String tipo, double precio, String guia, String telefono) {
        super(nombre, tipo, precio);
        this.guia = guia;
        this.telefono = telefono;
    }

    public String getGuia() { return guia; }
    public String getTelefono() { return telefono; }

    @Override
    public void registrar() {
        System.out.println("[OK] Tour registrado: " + getNombre());
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return super.toString() + " | Guia: " + guia + " | Tel: " + telefono;
    }
}