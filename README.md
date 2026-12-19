# LlanquihueTourApp

## Desarrollo Orientado a Objetos I - Semana 9

Aplicación en Java Swing para registrar rutas gastronómicas, paseos lacustres y excursiones culturales de Llanquihue Tour. Los servicios se guardan en un archivo de texto.

## Clonar y ejecutar

1. Con Git instalado, abre una terminal y ejecuta el siguiente comando.

```bash
git clone -b semana9 https://github.com/Mitzunie/llanquihue-tour.git
```

2. En IntelliJ IDEA, selecciona **File > Open** y abre la carpeta `llanquihue-tour`.
3. Selecciona el JDK 25 en **File > Project Structure > Project**.
4. Abre `src/ui/Main.java` y ejecuta `Main.main()`. Usa la carpeta raíz del proyecto como directorio de trabajo para que se encuentre `src/datos/servicios.txt`.

## Uso

- Elige uno de los tres botones superiores para registrar un servicio. Ingresa el nombre, las horas y el dato propio de ese tipo de servicio.
- Si quieres asignar un guía, completa su nombre y teléfono. Puedes dejar ambos campos vacíos.
- **Buscar** muestra los servicios cuyo nombre contiene el texto escrito.
- **Filtrar por tipo** muestra solo la categoría elegida. **Ver todos** recupera la lista completa.
- Al abrir el programa, se cargan automáticamente los servicios desde el archivo de texto.

## Clases principales

- En `model`, `ServicioTuristico` implementa `Registrable` y puede crear un objeto `Guia` con nombre y teléfono.
- `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` heredan de `ServicioTuristico`. Cada una agrega su propio dato a `mostrarResumen()`.
- `Validacion` revisa los textos. Los setters y las validaciones usan `DatoInvalidoException` para avisar de errores.
- En `data`, `GestorServicios` administra un `ArrayList<Registrable>`, busca y filtra. `ArchivoServicios` lee y guarda los registros en el TXT. El formulario y el lector usan `ServicioTuristico.crear()` para construir cada objeto.
- En `ui`, `Main` abre la ventana e `Interfaz` maneja los botones, los formularios y la lista.

## Archivo de datos

El archivo `src/datos/servicios.txt` incluye siete registros iniciales. Cada línea contiene el tipo, nombre, duración en horas y detalle del servicio. Si se asigna un guía, se agregan al final su nombre y teléfono.

```text
RUTA;Sabores de Puerto Varas;3;5
PASEO;Navegación Lago Llanquihue;2;Catamarán
EXCURSION;Museo Colonial Alemán;3;Frutillar
```

## Autor

Vicente Javier Valdés Lizama · Duoc UC
