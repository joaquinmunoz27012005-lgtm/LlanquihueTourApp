package app;

import data.GestorDatos;
import data.GestorEntidades;
import model.*;
import utils.RutInvalidoException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorDatos gestorDatos = new GestorDatos();
        GestorEntidades gestorEntidades = new GestorEntidades();

        ArrayList<Tour> tours = gestorDatos.cargarTours("resources/tours.txt");

        try {
            Direccion dirLlanquihue = new Direccion("Av. Prat 210", "Llanquihue", "Los Lagos");
            gestorEntidades.agregar(new Cliente("Camila Soto", new Rut("18456789-2"), dirLlanquihue, "camila@correo.cl"));
            gestorEntidades.agregar(new Guia("Carlos Soto", new Rut("15987654-K"), dirLlanquihue, "Gastronomia local"));
            new Rut("123-MALO");
        } catch (RutInvalidoException e) {
            System.out.println("[AVISO] " + e.getMessage());
        }

        Scanner sc = new Scanner(System.in);
        boolean activo = true;

        while (activo) {
            System.out.println("\n=== LLANQUIHUE TOUR ===");
            System.out.println("1. Listar tours ");
            System.out.println("2. Filtrar tours por tipo ");
            System.out.println("3. Buscar tour por nombre");
            System.out.println("4. Registrar cliente");
            System.out.println("5. Ver entidades registradas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            String op = sc.nextLine().trim();
            switch (op) {
                case "1" -> tours.forEach(System.out::println);
                case "2" -> {
                    System.out.print("Tipo: ");
                    List<Tour> filtrados = gestorDatos.buscarTour(tours, sc.nextLine());
                    if (filtrados.isEmpty()) System.out.println("No hay coincidencias.");
                    else filtrados.forEach(System.out::println);
                }
                case "3" -> {
                    System.out.print("Nombre del tour: ");
                    Tour t = gestorDatos.buscarTour(sc.nextLine());
                    System.out.println(t != null ? t : "Tour no encontrado.");
                }
                case "4" -> {
                    try {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine().trim();
                        System.out.print("RUT (ej: 19222333-4): ");
                        Rut rut = new Rut(sc.nextLine().trim());
                        System.out.print("Correo: ");
                        String correo = sc.nextLine().trim();
                        Direccion dir = new Direccion("Centro", "Llanquihue", "Los Lagos");
                        gestorEntidades.agregar(new Cliente(nombre, rut, dir, correo));
                    } catch (RutInvalidoException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case "5" -> gestorEntidades.listarPorTipo();
                case "0" -> activo = false;
                default -> System.out.println("Opcion invalida.");
            }
        }
        sc.close();
    }
}