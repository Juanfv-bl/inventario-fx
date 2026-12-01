# Sistema de Gestión de Inventario

Aplicación de escritorio en **JavaFX** para administrar productos y categorías, con persistencia en **MySQL** (JDBC), arquitectura **MVC** y patrón **DAO/Repository**.

## Requisitos

- JDK 21
- Maven 3.9 o superior
- MySQL 8.x en ejecución
- Scene Builder (opcional, para editar los `.fxml`)

## Instalación

1. Crear la base de datos y las tablas:

   ```bash
   mysql -u root -p < sql/01_crear_base_de_datos.sql
   ```

2. (Opcional) Cargar datos de ejemplo:

   ```bash
   mysql -u root -p < sql/02_datos_de_ejemplo.sql
   ```

3. Configurar la conexión. Por defecto usa `localhost:3306`, usuario `root` y clave vacía. Para cambiarlo, definir variables de entorno antes de ejecutar:

   | Variable      | Valor por defecto                                   |
   |---------------|-----------------------------------------------------|
   | `DB_URL`      | `jdbc:mysql://localhost:3306/inventario_db?...`      |
   | `DB_USER`     | `root`                                              |
   | `DB_PASSWORD` | (vacía)                                             |

   Ejemplo en Windows (PowerShell):

   ```powershell
   $env:DB_USER="root"; $env:DB_PASSWORD="mi_clave"
   ```

## Ejecución

```bash
mvn clean javafx:run
```

Desde el IDE (IntelliJ / NetBeans / Eclipse) ejecutar la clase `inventario.Launcher`.

## Estructura

```
src/main/java/inventario
├── App.java / Launcher.java
├── model         Identificable, Categoria, Producto (abstracta), ProductoFisico, ProductoDigital, ProductoFactory
├── dao           Conexion, CategoriaDAO, ProductoDAO y sus implementaciones (JDBC + PreparedStatement)
├── repository    CategoriaRepository, ProductoRepository (trabajan sobre interfaces DAO)
├── controller    MainController, CategoriaController, ProductoController, ProductoFormController
└── util          Alertas, AppContext
src/main/resources/inventario
├── view          main.fxml, productos.fxml, categorias.fxml, producto-form.fxml
└── css           styles.css
```

## Arquitectura

- **Model**: entidades y reglas de negocio (precio > 0, stock >= 0, nombre obligatorio).
- **View**: archivos FXML diseñados para Scene Builder.
- **Controller**: manejan eventos y actualizan la interfaz. No contienen SQL ni abren conexiones.
- **DAO**: ejecuta el SQL con `PreparedStatement` y `try-with-resources`.
- **Repository**: único punto de acceso de los controladores a los datos.
- **Conexion**: centraliza los parámetros y permite obtener y cerrar conexiones.

## Funcionalidades

- CRUD de categorías (no permite eliminar una categoría con productos asociados).
- CRUD de productos con ComboBox de categoría y de tipo (FISICO / DIGITAL).
- Filtro dinámico en tiempo real por nombre o categoría, y filtro por categoría.
- Al seleccionar una fila, sus datos se cargan en el formulario.
- Ventana secundaria modal para registrar o editar productos (recibe la categoría seleccionada).
- Validaciones con mensajes comprensibles (`NumberFormatException`, `IllegalArgumentException`, `SQLException`).
- Valor total del inventario calculado con polimorfismo (`calcularValorInventario()`).

## Entregables

| Entregable                          | Ubicación                                |
|-------------------------------------|------------------------------------------|
| Proyecto JavaFX                     | `src/`, `pom.xml`                        |
| Script SQL                          | `sql/01_crear_base_de_datos.sql`         |
| Diagrama entidad-relación           | `docs/diagrama_er.png`                   |
| Diagrama de clases UML              | `docs/diagrama_clases.png`               |
| Evidencias de funcionamiento        | `docs/evidencias/` (capturas de pantalla)|

## Commits sugeridos

```
feat: crear modelo de categorias
feat: implementar herencia de productos
feat: configurar conexion mysql
feat: implementar DAO de categorias
feat: implementar DAO de productos
feat: implementar repository de categorias y productos
feat: diseñar vista principal en JavaFX
feat: implementar CRUD de categorias
feat: implementar CRUD de productos
feat: agregar filtro dinamico y ventana secundaria
fix: corregir validaciones del formulario
docs: agregar README y diagramas
```
