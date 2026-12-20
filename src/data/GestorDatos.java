package data;

import model.Tour;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorDatos {
    private final Map<String, Tour> toursPorNombre = new HashMap<>();

    public ArrayList<Tour> cargarTours(String rutaArchivo) {
        ArrayList<Tour> tours = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) continue;
                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    String nombre = partes[0].trim();
                    String tipo = partes[1].trim();
                    double precio = Double.parseDouble(partes[2].trim());
                    String guia = partes[3].trim();
                    String telefono = partes[4].trim();

                    Tour tour = new Tour(nombre, tipo, precio, guia, telefono);
                    tours.add(tour);
                    toursPorNombre.put(normalizar(nombre), tour);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar tours: " + e.getMessage());
        }
        return tours;
    }
    public Tour buscarTour(String nombre) {
        return toursPorNombre.get(normalizar(nombre));
    }
    public List<Tour> buscarTour(List<Tour> lista, String tipo) {
        List<Tour> resultado = new ArrayList<>();
        String buscado = normalizar(tipo);
        for (Tour t : lista) {
            if (normalizar(t.getTipo()).equals(buscado)) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    private String normalizar(String texto) {
        if (texto == null) return "";
        String sinTildes = Normalizer.normalize(texto.trim().toLowerCase(), Normalizer.Form.NFD);
        return sinTildes.replaceAll("\\p{M}", "");
    }
}