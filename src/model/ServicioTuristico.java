package model;

public abstract class ServicioTuristico {
    private String nombre;
    private String tipo;
    private double precio;

    public ServicioTuristico(String nombre, String tipo, double precio) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return nombre + " | Tipo: " + tipo + " | $" + precio;
    }
}