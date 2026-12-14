# Guía de exposición · Vértice Racing Engineering

**Sistema de Asistencia para la Configuración y Optimización de Monoplazas**  
Programación II · Java 17 · Swing

La aplicación parte de un reglaje para cada circuito de F1 22. El piloto indica cómo se comportó el coche, revisa la propuesta y decide si la aplica. La bitácora registra las mediciones de las pruebas y calcula la mejora cuando las vueltas son comparables.

## Un formulario, dos paquetes

| Archivo o grupo | Qué hace |
| --- | --- |
| `vista/FrmVertice.java` y `FrmVertice.form` | La ventana de NetBeans contiene las pestañas **Puesta a punto** y **Bitácora**, sus menús y controles. |
| `vista/ControlReglajes.java` | Gestiona la selección del circuito, el reglaje actual, la retroalimentación y la propuesta. |
| `vista/ControlBitacora.java` | Conecta el formulario de pruebas con la colección, la tabla y el resumen. |
| `vista/CarMap.java` | Dibuja el monoplaza y detecta la parte seleccionada. |
| `modelo/Tuning.java` | Define circuitos, parámetros, valores válidos y reglas de recomendación. |
| `modelo/PruebaReglaje.java`, sus subclases y `BitacoraPruebas.java` | Representan y administran los registros de prueba. |
| `modelo/ArchivosReglaje.java` y `ArchivosPruebas.java` | Guardan y recuperan los datos mediante archivos DAT y CSV. |

### Mostrar Design y Source

1. Abre el proyecto en NetBeans. En **Source Packages → vista**, abre `FrmVertice.java` y pulsa **Design**.
2. En **Bitácora**, selecciona **Registrar** en la vista previa o en **Inspector / Navigator**. Cambia **Properties → text** a «Registrar prueba». Guarda con **Ctrl+S** en NetBeans y ejecuta con **F6**.
3. Vuelve a **Source**. Explica que NetBeans usa `FrmVertice.form` para generar `initComponents()` y que los controladores enlazan los componentes con las acciones. El dibujo de `CarMap` y los datos de las tablas se preparan durante la ejecución.

Al iniciar, `FrmVertice.main` abre la ventana en el hilo de eventos de Swing. `initComponents()` crea la interfaz y los controladores conectan los eventos con la lógica. Por ejemplo, haz doble clic en **Registrar** en Design para abrir `btnRegistrarActionPerformed`. Ese método llama a `ControlBitacora.registrarPrueba`. Este método usa `leerFormulario` para crear la prueba y la entrega al modelo.

## Puesta a punto

`ControlReglajes` carga el perfil de cada circuito, sincroniza la categoría con el mapa y muestra los parámetros en la tabla. La columna **Actual** se puede editar. En **Propuesta** aparecen los valores que sugiere el motor.

1. **Generar propuesta** llama a `ControlReglajes.generarPropuesta`. El controlador envía a `Tuning.recommend` el circuito, el reglaje actual y la retroalimentación con el síntoma y su intensidad.
2. El método recorre las implementaciones de `ReglaAjuste` y llama a `regla.sugerir(...)` cuando encuentra la que atiende el síntoma. Java ejecuta el método de la clase concreta. Este es un ejemplo de polimorfismo.
3. El motor devuelve un `Recommendation` con un `Setup` y una explicación. `Parameter` define los límites y pasos admisibles. **Aplicar propuesta** convierte el reglaje sugerido en el actual.

Cada perfil tiene en cuenta rectas, curvas y desniveles. Monza parte con poca carga para sus rectas largas y Mónaco prioriza el agarre en curvas lentas. Los perfiles son puntos de partida para asfalto seco. El piloto traslada los valores al juego y evalúa el resultado en pista.

## Qué demuestra la bitácora

`PruebaReglaje` es una clase abstracta con atributos privados para el nombre, el circuito, el tiempo de referencia, el tiempo de prueba y la comparabilidad. Expone métodos de acceso y usa `setNombre` para validar el nombre. Cada subclase llama a `super(...)` y agrega su propia medición.

| Subclase | Medición |
| --- | --- |
| `PruebaAerodinamica` | Velocidad punta en km/h. |
| `PruebaLlantas` | Temperatura de llantas en °C. |
| `PruebaFrenos` | Distancia de frenado en m. |

- **Polimorfismo.** `BitacoraPruebas` guarda los tres tipos en un solo `ArrayList<PruebaReglaje>`. Al cargar la tabla, cada objeto responde a `generarResumen()` con su propia medición.
- **Interfaces.** `IValidable.validar()` comprueba los datos de las pruebas y los perfiles. `IExportable.filasCsv()` permite escribir las filas de reglajes y de pruebas usando el mismo código de exportación.
- **Swing y eventos.** El formulario usa botones, un selector de circuito, el control de tipo, una casilla de comparabilidad y una `JTable`. Registrar, modificar, eliminar o cargar los datos actualiza la tabla. Si comparas dos vueltas, la diferencia es **referencia menos prueba**. La `JProgressBar` indica qué proporción de los registros es comparable.

## Archivos

| Archivo | Contenido y uso |
| --- | --- |
| `reglajes.dat` | Guarda y recupera el reglaje actual y la retroalimentación de cada circuito. |
| `pruebas.dat` | Guarda y recupera la colección de pruebas que aparece en la bitácora. |
| CSV de reglaje | Contiene los valores actuales de un circuito. El programa puede escribirlo y volver a leerlo. |
| CSV de bitácora | Exporta las pruebas, sus mediciones y resultados como texto. |

Como en **SerializacionArchivos**, las clases que se guardan implementan `Serializable`. `ObjectOutputStream.writeObject` escribe la lista y `ObjectInputStream.readObject` la recupera. Estos flujos de objetos se apoyan en `FileOutputStream` y `FileInputStream` para acceder al archivo. Como en **CargarArchivos**, el programa usa archivos de texto y un selector de archivos. El CSV usa UTF-8. `BufferedWriter` escribe filas y `BufferedReader` lee y valida el CSV de reglaje con `readLine`. Los flujos se cierran con `try` con recursos.

## Demostración para dos integrantes

| Integrante | Qué desarrolla y explica |
| --- | --- |
| Persona 1 | Paquete `modelo`. Explica las reglas, las clases de prueba, el polimorfismo, la colección y los archivos. |
| Persona 2 | Paquete `vista`. Edita `FrmVertice` en **Design**, desarrolla los controladores y muestra el funcionamiento de la ventana. |

1. **Persona 2.** Cambia el texto de **Registrar** desde **Design** y ejecuta con **F6**.
2. **Persona 1.** En **Puesta a punto**, selecciona Monza y parte del reglaje base. Con **Subviraje en curvas rápidas** e intensidad **2**, genera una propuesta. Muestra el alerón delantero de **8 a 10** y señala en `Tuning.java` la llamada polimórfica a `sugerir`.
3. **Persona 2.** En la bitácora, registra «Ala Monza», de tipo **Aerodinámica**, circuito Monza, referencia de **90,0 s**, prueba de **89,5 s**, velocidad de **320 km/h** y vueltas comparables. Muestra la mejora de **0,5 s**.
4. **Persona 1.** Guarda la bitácora desde **Archivo**, cierra el programa, vuelve a abrirlo y carga la bitácora. Muestra la fila recuperada y exporta el CSV. Explica que la misma lista de objetos conserva sus tipos y mediciones después de serializar y leer.
