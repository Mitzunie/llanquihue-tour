# LlanquihueTourApp

## Desarrollo Orientado a Objetos I - Semana 8

La aplicación permite registrar y consultar servicios de Llanquihue Tour en una ventana de Java Swing. Al iniciar, muestra seis servicios de ejemplo. Los nuevos registros se mantienen durante la ejecución.

## Paquetes y clases

- **model** contiene la interfaz `Registrable`, que declara `mostrarResumen()`. La clase `ServicioTuristico` implementa esta interfaz y reúne el nombre y la duración. Sus tres subclases personalizan el resumen. `RutaGastronomica` agrega las paradas, `PaseoLacustre` la embarcación y `ExcursionCultural` el lugar histórico. La clase `Guia` se conserva de semanas anteriores.
- **data** contiene `GestorEntidades`. Guarda los objetos en un `ArrayList<Registrable>`, recorre la lista con un ciclo for-each y usa `instanceof` para identificar el tipo de servicio. Luego llama a `mostrarResumen()` para obtener los datos de cada objeto.
- **ui** contiene `Main`, que abre la ventana con `JFrame`, e `Interfaz`, que muestra los botones de registro y la lista de servicios.

## Ejecución

1. Abrir el proyecto de la rama `semana8` en IntelliJ IDEA con JDK 25 o posterior.
2. Compilar el proyecto y ejecutar `src/ui/Main.java`.
3. Pulsar **Ruta gastronómica**, **Paseo lacustre** o **Excursión cultural**.
4. Ingresar el nombre, la duración en horas y el dato específico del servicio. Las horas y las paradas deben ser números enteros positivos.
5. Pulsar **Guardar** para ver el registro al final de la lista o **Cancelar** para volver sin guardar.

## Autor

Vicente Javier Valdés Lizama
