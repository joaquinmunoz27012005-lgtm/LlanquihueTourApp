package data;

import model.Cliente;
import model.Guia;
import model.Registrable;
import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {
    private final List<Registrable> entidades = new ArrayList<>();

    public void agregar(Registrable entidad) {
        entidades.add(entidad);
        entidad.registrar();
    }

    public void listarPorTipo() {
        System.out.println("\n--- ENTIDADES REGISTRADAS ---");
        for (Registrable r : entidades) {
            if (r instanceof Cliente) {
                System.out.print("[CLIENTE] ");
            } else if (r instanceof Guia) {
                System.out.print("[GUIA] ");
            }
            r.mostrarDatos();
        }
    }
}