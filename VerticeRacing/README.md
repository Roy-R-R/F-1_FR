# Vértice Racing Engineering

**Sistema de Asistencia para la Configuración y Optimización de Monoplazas**  
Proyecto de Programación II · Java Swing · F1 22

La aplicación propone un reglaje inicial para cada circuito, identifica las piezas ajustables sobre un esquema interactivo del monoplaza y usa la retroalimentación de cada prueba para sugerir cambios. También permite registrar y comparar vueltas en una bitácora.

## Ejecutar la aplicación

Usa un **JDK 17 o posterior**. El ZIP incluye un proyecto **Java con Ant** que NetBeans puede abrir directamente.

### Abrir y editar en NetBeans

1. Descomprime el ZIP.
2. En NetBeans, elige **File → Open Project** y selecciona la carpeta `VerticeRacing`.
3. Abre **Source Packages → vista → FrmVertice.java** y pulsa **Design**. El formulario reúne las dos pestañas de la aplicación.
4. En **Bitácora**, selecciona el botón **Registrar**. En **Properties**, cambia **text** a **Registrar prueba**. Guarda con **Ctrl+S** en NetBeans y pulsa **F6** (**Run Project**) para ver el cambio.

La clase principal es `vista.FrmVertice`. Conserva `src/vista/FrmVertice.java` junto a `src/vista/FrmVertice.form`. NetBeans usa el archivo `.form` para editar el diseño y generar `initComponents()`. Puedes seleccionar componentes en **Inspector / Navigator** y agregarlos desde **Palette**.

En **Source Packages** aparecen dos paquetes, como en el ejemplo **tiendaVideojuegos**.

| Paquete | Carpeta | Responsabilidad |
| --- | --- | --- |
| `modelo` | `src/modelo` | Datos, recomendaciones, clases de prueba y archivos DAT y CSV. |
| `vista` | `src/vista` | Ventana, mapa interactivo, bitácora y componentes Swing. |

### Ejecutar el JAR

Abre una terminal en la carpeta donde está `VerticeRacing.jar`. El siguiente comando funciona en Windows, macOS y Linux.

```text
java -jar VerticeRacing.jar
```

`java -version` muestra la versión instalada. El programa abre una ventana de escritorio y usa las bibliotecas incluidas en el JDK.

### Compilar desde el código fuente

En macOS o Linux, ejecuta estos comandos en la carpeta del proyecto.

```bash
javac -encoding UTF-8 -d out src/modelo/*.java src/vista/*.java
java -cp out vista.FrmVertice
```

En Windows, abre PowerShell en la carpeta del proyecto.

```powershell
$fuentes = Get-ChildItem 'src' -Recurse -Filter '*.java' -File | Select-Object -ExpandProperty FullName
javac -encoding UTF-8 -d out $fuentes
java -cp out vista.FrmVertice
```

## Probar un reglaje

1. En **Puesta a punto**, usa **Circuito** para cargar el perfil. El reglaje inicial está pensado para asfalto seco.
2. Haz clic en una zona del esquema o elige la categoría que quieres revisar. Puedes ver los alerones, el camber o caída de las ruedas, la presión de los cuatro neumáticos, el diferencial y el sistema de frenos. En frenos, el reparto delantero indica qué porcentaje de la fuerza de frenado se asigna al eje frontal.
3. Haz doble clic en una celda de **Actual** para editarla. Escribe el valor y pulsa **Enter**. Introduce los valores en el menú de configuración del monoplaza del juego y da unas vueltas.
4. Elige el **Síntoma** y la **Intensidad**. Puedes añadir una observación en **Notas**. El motor de recomendaciones usa el síntoma y la intensidad.
5. Pulsa **Generar propuesta**. La aplicación muestra la primera categoría con ajustes sugeridos. Compara **Actual** y **Propuesta** y lee el motivo del cambio.
6. Si decides adoptar el cambio, pulsa **Aplicar propuesta** y copia manualmente los valores en el menú de F1 22. Repite la prueba con condiciones parecidas. Puedes volver al reglaje inicial con **Restablecer base**.

El efecto de un cambio se evalúa con vueltas en el juego y depende del estilo de conducción y las condiciones de la prueba.

## Guardar, cargar y compartir reglajes

Usa el menú **Archivo** para trabajar con los datos.

| Opción | Resultado |
| --- | --- |
| **Guardar sesión (.dat)** | Guarda el reglaje actual y la retroalimentación de los cinco circuitos en `reglajes.dat`, en la carpeta desde la que ejecutaste Java. |
| **Cargar sesión (.dat)** | Recupera los datos de ese archivo. Para obtener una propuesta a partir de los datos recuperados, pulsa **Generar propuesta**. |
| **Escribir reglaje en CSV…** | Elige un destino y guarda los 12 valores actuales del circuito seleccionado en un archivo de texto UTF-8. |
| **Leer reglaje desde CSV…** | Elige un CSV creado con la aplicación. Al validar el archivo completo, el programa selecciona el circuito indicado en el CSV y carga su reglaje. |

Para conservar tus datos entre ejecuciones, guarda la sesión antes de cerrar. Para retomar una sesión, ejecuta Java desde la misma carpeta y elige **Cargar sesión (.dat)**.

Puedes llevar el `reglajes.dat` de la versión anterior a la carpeta desde la que vas a ejecutar esta versión y abrirlo con **Cargar sesión (.dat)**.

## Registrar y comparar pruebas

1. Abre **Bitácora**. Completa **Nombre de la prueba**, **Circuito**, **Referencia (s)** y **Prueba (s)**. Los campos numéricos aceptan punto o coma decimal.
2. Elige **Aerodinámica**, **Llantas** o **Frenos**. Se habilita el campo de medición correspondiente, **Velocidad punta (km/h)**, **Temperatura de llantas (°C)** o **Distancia de frenado (m)**.
3. Marca **Vueltas comparables** cuando hayas registrado ambos tiempos en condiciones semejantes. La mejora en segundos se calcula restando el tiempo de la prueba al de referencia. Un valor positivo indica una vuelta más rápida. La barra muestra cuántas pruebas del total se marcaron como comparables.
4. Pulsa **Registrar**. Selecciona una fila para recuperar sus datos en el formulario y usar **Modificar** o **Eliminar**. Para capturar otra prueba, pulsa **Limpiar** y completa el formulario. La tabla y el resumen se actualizan después de cada cambio.

En **Archivo**, usa **Guardar bitácora (.dat)** (`Ctrl+S`), **Cargar bitácora (.dat)** (`Ctrl+O`) o **Exportar bitácora a CSV…** (`Ctrl+E`). `pruebas.dat` se guarda en la carpeta desde la que ejecutaste Java. En **Gestión** puedes limpiar el formulario (`Ctrl+L`) o eliminar la fila seleccionada (`Ctrl+Supr`). En **Ayuda → Acerca de** (`F1`) se muestra la información del proyecto. En macOS se usa `Cmd` en los atajos indicados con `Ctrl`.

## Circuitos y material para la exposición

La aplicación incluye Spa-Francorchamps, Monza, Mónaco, Barcelona-Catalunya y Suzuka. La guía explica el formulario, el polimorfismo y los archivos. Incluye una demostración para dos integrantes. [Guía de exposición](GUIA-EXPOSICION.md)
