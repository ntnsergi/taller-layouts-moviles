# Informe de Implementación: Registro de Medidores, Visualización y Persistencia con SQLite

## 1. Descripción General

Se implementó el módulo de gestión de medidores en la aplicación Android (`Ejemplo1vistas`), permitiendo:
1. Navegar desde la pantalla principal de inicio (`HOME`) hacia el registro de medidas o hacia la lista de medidores guardados.
2. Registrar los datos de un medidor (código, lectura en m³, barrio, coordenadas GPS opcionales y fecha automática en formato `dd/MM/yyyy`).
3. Almacenar los registros de forma local mediante **SQLite** (`SQLiteOpenHelper`).
4. Consultar y mostrar los medidores almacenados en tarjetas rectangulares (`MaterialCardView`).

---

## 2. Arquitectura y Flujo de Navegación

```mermaid
flowchart LR
    A[HOME / [activity_home.xml](file:///C:/Users/Usuario%20iTC/AndroidStudioProjects/Ejemplo1vistas/app/src/main/res/layout/activity_home.xml)] -->|Botón Acceder Medidor| B[RegistrarMedidaActivity / [activity_medidor.xml](file:///C:/Users/Usuario%20iTC/AndroidStudioProjects/Ejemplo1vistas/app/src/main/res/layout/activity_medidor.xml)]
    A -->|Botón Ver medidores| C[VerMedidoresActivity / [activity_ver_medidores.xml](file:///C:/Users/Usuario%20iTC/AndroidStudioProjects/Ejemplo1vistas/app/src/main/res/layout/activity_ver_medidores.xml)]
    B -->|guardarMedidor| D[(SQLite: medidores.db)]
    D -->|obtenerMedidores| C
    C -->|Infla tarjetas| E[item_medidor.xml](file:///C:/Users/Usuario%20iTC/AndroidStudioProjects/Ejemplo1vistas/app/src/main/res/layout/item_medidor.xml)
```

### Archivos involucrados

| Archivo | Tipo | Responsabilidad |
| :--- | :--- | :--- |
| `MedidorDbHelper.kt` | Base de datos (Kotlin) | Define el modelo `Medidor`, crea la base `medidores.db` e implementa `guardarMedidor()` y `obtenerMedidores()`. |
| `MedidorActivity.kt` | Activity (Kotlin) | Contiene la clase `RegistrarMedidaActivity` encargada de validar los campos, obtener ubicación y guardar en SQLite. |
| `activity_medidor.xml` | Layout XML | Formulario de ingreso de datos del medidor y botón de captura de ubicación GPS. |
| `VerMedidoresActivity.kt` | Activity (Kotlin) | Consulta la base de datos y genera dinámicamente las tarjetas en pantalla. |
| `activity_ver_medidores.xml` | Layout XML | Contenedor con `ScrollView` y `LinearLayout` para listar las tarjetas de medidores. |
| `item_medidor.xml` | Layout XML | Plantilla de tarjeta rectangular (`MaterialCardView`) que muestra código, fecha, lectura, barrio y ubicación. |
| `HOME.java` / `activity_home.xml` | Activity / Layout (Java/XML) | Pantalla puente con botones para ir a **Registrar Medida** y **Ver medidores**. |
| `AndroidManifest.xml` | Configuración | Declara permisos de ubicación y registra `RegistrarMedidaActivity` y `VerMedidoresActivity`. |

---

## 3. Implementación de la Base de Datos SQLite (`MedidorDbHelper.kt`)

Se utilizó la API nativa de Android `SQLiteOpenHelper` para crear la base de datos local `medidores.db` (versión `1`) sin dependencias externas.

### Estructura de la tabla `medidores`

| Columna | Tipo SQL | Restricciones | Descripción |
| :--- | :--- | :--- | :--- |
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Identificador único autogenerado. |
| `codigo` | `TEXT` | `NOT NULL` | Código del medidor ingresado por el usuario. |
| `lectura` | `TEXT` | `NOT NULL` | Lectura del medidor en metros cúbicos (m³). |
| `barrio` | `TEXT` | `NOT NULL` | Barrio o sector donde se registró la medida. |
| `latitud` | `TEXT` | `NOT NULL` | Latitud GPS o `"--"` si no se capturó ubicación. |
| `longitud` | `TEXT` | `NOT NULL` | Longitud GPS o `"--"` si no se capturó ubicación. |
| `fecha` | `TEXT` | `NOT NULL` | Fecha del registro en formato `dd/MM/yyyy`. |

### Operaciones implementadas

* **`guardarMedidor(...)`**: Abre la base en modo escritura (`writableDatabase`), empaqueta los valores en `ContentValues` y ejecuta `db.insert("medidores", null, values)`. Devuelve el ID insertado o `-1` en caso de error.
* **`obtenerMedidores()`**: Abre la base en modo lectura (`readableDatabase`), ejecuta `SELECT * FROM medidores ORDER BY id DESC` y recorre el `Cursor` para construir y retornar una lista de objetos `Medidor`.

---

## 4. Pantalla de Registro (`RegistrarMedidaActivity` / `activity_medidor.xml`)

### Diseño (`activity_medidor.xml`)
Incluye un `ScrollView` con `ConstraintLayout` que contiene:
* `etCodigoMedidor`: `EditText` para el código del medidor.
* `etLecturaMetros`: `EditText` con `android:inputType="numberDecimal"` para restringir la lectura a valores numéricos decimales.
* `etBarrio`: `EditText` para el nombre del barrio.
* `btnObtenerUbicacion` y `tvCoordenadas`: Solicita permisos de ubicación (`ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION`) y muestra latitud y longitud usando `LocationManager`.
* `btnGuardar`: Ejecuta el guardado en SQLite.

### Lógica e integración con SQLite (`MedidorActivity.kt`)
1. Se instancia `dbHelper = MedidorDbHelper(this)` en `onCreate`.
2. Al pulsar **Guardar**, el método `guardarMedida()` valida que `codigo`, `lectura` y `barrio` no estén vacíos.
3. Si no se obtuvieron coordenadas GPS, asigna `"--"` para cumplir la restricción `NOT NULL`.
4. Genera la fecha del sistema con `SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())`.
5. Inserta el registro mediante `dbHelper.guardarMedidor(...)`, muestra un `Toast` de confirmación y limpia los campos del formulario.

---

## 5. Pantalla de Visualización (`VerMedidoresActivity`)

### Diseño de lista y tarjeta
* **`activity_ver_medidores.xml`**: Contiene el título `"Medidores Registrados"`, un `TextView` (`tvSinMedidores`) para el estado vacío y un `ScrollView` con un `LinearLayout` vertical (`contenedorMedidores`).
* **`item_medidor.xml`**: Utiliza `MaterialCardView` con bordes redondeados (`8dp`), borde (`1dp`) y elevación (`2dp`). En la fila superior ubica el código del medidor a la izquierda y la fecha (`dd/MM/yyyy`) a la derecha; debajo muestra lectura, barrio y ubicación.

### Carga de datos (`VerMedidoresActivity.kt`)
1. En `onCreate` se inicializa `MedidorDbHelper(this)` y se invoca `cargarMedidores()`.
2. `cargarMedidores()` obtiene la lista desde SQLite con `dbHelper.obtenerMedidores()`.
3. Si la lista está vacía, muestra `tvSinMedidores`.
4. Si existen registros, usa `LayoutInflater.from(this)` para inflar `R.layout.item_medidor` por cada objeto `Medidor`, asigna los valores a cada `TextView` y añade la tarjeta a `contenedorMedidores` con `addView(tarjeta)`.

---

## 6. Enlace desde `HOME` y Configuración en `AndroidManifest.xml`

* En `activity_home.xml` se definieron los botones `button8` (**Acceder Medidor**) y `btnVerMedidores` (**Ver medidores**).
* En `HOME.java` se configuraron sus respectivos `Intent` hacia `RegistrarMedidaActivity.class` y `VerMedidoresActivity.class`.
* En `AndroidManifest.xml` se registraron ambas actividades con `android:exported="false"` para habilitar la navegación sin errores en tiempo de ejecución.

---

## 7. Verificación

* Compilación exitosa mediante `./gradlew :app:assembleDebug`.
* Validación funcional de navegación desde `HOME` hacia `RegistrarMedidaActivity` y `VerMedidoresActivity`, persistencia local de registros en `medidores.db` y renderizado de tarjetas con código y fecha en formato `dd/MM/yyyy`.

---

## 8. Anexos

### Anexo 1: Captura de pantalla de `HOME`

### Anexo 2: Captura de pantalla de `Registrar Medida`

### Anexo 3: Captura de pantalla de `Medidores Registrados`
