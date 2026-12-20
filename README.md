# LlanquihueTourApp — 

Prototipo modular en Java desarrollado en IntelliJ IDEA , modelando la operación de la agencia Llanquihue Tour en la Región de Los Lagos.

## Estructura de paquetes y archivos

- `resources/tours.txt`: fuente de datos en texto plano con formato `Nombre;Tipo;Precio;Guia;Telefono`.
- `src/utils/`
  - `RutInvalidoException.java`: excepción personalizada para validar el formato del RUT.
- `src/model/`
  - `Registrable.java`: interfaz con los métodos `registrar()` y `mostrarDatos()`.
  - `Rut.java` y `Direccion.java`: clases de apoyo para composición y validación.
  - `Persona.java`, `Cliente.java`, `Guia.java`: jerarquía de personas con encapsulamiento y `@Override`.
  - `ServicioTuristico.java` y `Tour.java`: jerarquía de servicios turísticos.
- `src/data/`
  - `GestorDatos.java`: lectura de `resources/tours.txt`, manejo de colecciones (`ArrayList` y `HashMap`) y búsqueda/filtrado sobrecargado.
  - `GestorEntidades.java`: lista polimórfica (`List<Registrable>`) y clasificación mediante `instanceof`.
- `src/app/`
  - `Main.java`: menú interactivo en consola y pruebas de validación.

## Clonar y ejecutar

1. Clona el repositorio:
   ```bash
   git clone [https://github.com/joaquinmunoz27012005-lgtm/LlanquihueTourApp.git](https://github.com/joaquinmunoz27012005-lgtm/LlanquihueTourApp.git)
   cd LlanquihueTourApp
