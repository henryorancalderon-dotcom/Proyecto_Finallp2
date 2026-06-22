# ProyectoFinalLP2 - Sistema de Gestión de Ventas
## Farmacia SaludPlus S.A.C.
### IES Cibertec - Lenguaje de Programación II (4691)

---

## Descripción
Sistema web desarrollado con **Spring Boot + JPA/Hibernate + Thymeleaf + MySQL + JasperReports + Spring Security**
que gestiona ventas, productos, clientes e inventario de una farmacia, con control de acceso por roles
y despliegue continuo en Microsoft Azure mediante GitHub Actions.

---

## Tecnologías utilizadas
| Tecnología              | Versión   |
|--------------------------|-----------|
| Java                     | 17        |
| Spring Boot               | 3.2.5     |
| Spring Data JPA           | 3.2.5     |
| Spring Security           | 3.2.5     |
| Thymeleaf                 | 3.2.5     |
| MySQL Connector            | 8.x       |
| JasperReports              | 6.21.3    |
| Bootstrap                  | 5.3.0     |
| GitHub Actions             | -         |
| Microsoft Azure App Service| -         |

---

## Módulos del sistema
- **Seguridad**: Login con Spring Security, roles ADMIN / VENDEDOR, gestión de sesiones HTTP
- **Clientes**: CRUD completo (listar, crear, editar, eliminar)
- **Productos**: CRUD completo (listar, crear, editar, eliminar)
- **Ventas**: Registro de ventas con múltiples productos, anulación, detalle
- **Reportes PDF**: Generados con JasperReports (productos y ventas)
- **API REST**: Endpoint `/api/productos` para consulta de stock

---

## Roles y gestión de sesiones

El sistema implementa **Spring Security** con autenticación basada en formulario y dos roles:

| Rol         | Usuario de prueba | Clave      | Permisos                                                                 |
|-------------|--------------------|------------|---------------------------------------------------------------------------|
| ADMINISTRADOR | `admin`            | `admin123` | Acceso total: mantenimientos, ventas, eliminar registros y ver reportes PDF |
| VENDEDOR      | `vendedor1`         | `vend123`  | Gestión de clientes, productos y ventas, sin eliminar ni ver reportes      |

La gestión de sesiones está configurada en `SecurityConfig.java`:
- Sesión HTTP única por usuario (`maximumSessions(1)`)
- Tiempo de expiración de sesión: 30 minutos (`server.servlet.session.timeout`)
- Cierre de sesión seguro en `/logout` que invalida la sesión y elimina la cookie `JSESSIONID`
- Las contraseñas se almacenan cifradas con **BCrypt** en la tabla `tb_usuario`

---

## Pasos para ejecutar en local

### 1. Crear la base de datos
Abrir **MySQL Workbench** y ejecutar el script:
```
BD_Farmacia.sql
```
Esto crea la tabla `tb_usuario` con los 2 usuarios de prueba (admin y vendedor1) además de
las tablas de categorías, productos, clientes, ventas y detalle de venta.

### 2. Verificar application.properties
El archivo está en:
`src/main/resources/application.properties`

Verificar usuario y contraseña de MySQL:
```properties
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/BD_Farmacia?useSSL=false&serverTimezone=America/Lima&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=
```

### 3. Abrir en Spring Tool Suite
- File → Import → Existing Maven Projects
- Seleccionar la carpeta `ProyectoFinalLP2`
- Esperar que descargue dependencias (requiere internet)

### 4. Ejecutar
- Click derecho sobre `ProyectoFinalLP2Application.java`
- Run As → Spring Boot App

### 5. Acceder al sistema
Abrir en el navegador:
```
http://localhost:8080
```
Será redirigido automáticamente a `/login`. Ingresar con cualquiera de los usuarios de prueba.

---

## Estructura del proyecto
```
ProyectoFinalLP2/
├── .github/workflows/
│   └── azure-deploy.yml
├── .gitignore
├── src/main/java/pe/cibertec/farmacia/
│   ├── ProyectoFinalLP2Application.java
│   ├── config/
│   │   └── SecurityConfig.java
│   ├── entidad/
│   │   ├── Usuario.java
│   │   ├── Categoria.java
│   │   ├── Producto.java
│   │   ├── Cliente.java
│   │   ├── Venta.java
│   │   └── DetalleVenta.java
│   ├── repositorio/
│   │   ├── UsuarioRepositorio.java
│   │   ├── CategoriaRepositorio.java
│   │   ├── ProductoRepositorio.java
│   │   ├── ClienteRepositorio.java
│   │   ├── VentaRepositorio.java
│   │   └── DetalleVentaRepositorio.java
│   ├── servicio/
│   │   ├── CategoriaServicio.java
│   │   ├── ProductoServicio.java
│   │   ├── ClienteServicio.java
│   │   ├── VentaServicio.java
│   │   └── impl/
│   │       ├── UsuarioDetailsServicio.java
│   │       ├── CategoriaServicioImpl.java
│   │       ├── ProductoServicioImpl.java
│   │       ├── ClienteServicioImpl.java
│   │       └── VentaServicioImpl.java
│   └── controlador/
│       ├── LoginControlador.java
│       ├── InicioControlador.java
│       ├── ClienteControlador.java
│       ├── ProductoControlador.java
│       ├── VentaControlador.java
│       ├── ReporteControlador.java
│       └── ApiControlador.java
├── src/main/resources/
│   ├── application.properties
│   ├── application-azure.properties
│   ├── reports/
│   │   ├── rpt_productos.jrxml
│   │   └── rpt_ventas.jrxml
│   └── templates/
│       ├── login.html
│       ├── acceso-denegado.html
│       ├── inicio.html
│       ├── cliente/
│       │   ├── ListadoCliente.html
│       │   └── FormCliente.html
│       ├── producto/
│       │   ├── ListadoProducto.html
│       │   └── FormProducto.html
│       ├── venta/
│       │   ├── ListadoVenta.html
│       │   ├── FormVenta.html
│       │   └── DetalleVenta.html
│       └── reporte/
│           └── MenuReporte.html
├── BD_Farmacia.sql
└── pom.xml
```

---

## URLs del sistema
| URL                         | Descripción                        | Acceso          |
|-----------------------------|-------------------------------------|------------------|
| /login                      | Formulario de inicio de sesión      | Público          |
| /                            | Redirige al listado de ventas       | ADMIN, VENDEDOR  |
| /inicio                     | Dashboard principal                  | ADMIN, VENDEDOR  |
| /cliente/listar              | Listado de clientes                  | ADMIN, VENDEDOR  |
| /cliente/eliminar/{id}       | Eliminar cliente                     | Solo ADMIN       |
| /producto/listar             | Listado de productos                 | ADMIN, VENDEDOR  |
| /producto/eliminar/{id}      | Eliminar producto                    | Solo ADMIN       |
| /venta/listar                | Listado de ventas                    | ADMIN, VENDEDOR  |
| /venta/nuevo                  | Formulario nueva venta               | ADMIN, VENDEDOR  |
| /venta/anular/{id}           | Anular venta                         | Solo ADMIN       |
| /reporte/menu                | Menú de reportes                     | Solo ADMIN       |
| /reporte/productos/pdf       | Reporte PDF de productos             | Solo ADMIN       |
| /reporte/ventas/pdf          | Reporte PDF de ventas                | Solo ADMIN       |
| /api/productos               | API REST de productos con stock      | ADMIN, VENDEDOR  |
| /logout                      | Cerrar sesión                        | Autenticado      |

---

## Repositorio en GitHub

Para subir el proyecto a GitHub:

```bash
cd ProyectoFinalLP2
git init
git add .
git commit -m "Proyecto final LP2 - Farmacia SaludPlus S.A.C."
git branch -M main
git remote add origin https://github.com/TU_USUARIO/ProyectoFinalLP2.git
git push -u origin main
```

El archivo `.gitignore` ya excluye `target/`, archivos de configuración local de Eclipse/STS
y archivos compilados, dejando el repositorio limpio.

---

## Despliegue en Microsoft Azure con GitHub Actions

El workflow `.github/workflows/azure-deploy.yml` automatiza la compilación y el despliegue
cada vez que se hace `push` a la rama `main`. Pasos para configurarlo:

### 1. Crear el recurso en Azure
1. Ingresar a [portal.azure.com](https://portal.azure.com)
2. Crear un **Azure Database for MySQL** (Flexible Server) para alojar `BD_Farmacia`
3. Crear un **Azure App Service** (plan Linux, runtime Java 17) con el nombre
   `farmacia-saludplus-lp2` (o actualizar el nombre en el workflow si se usa otro)
4. En **Configuration → Application settings** del App Service, agregar las variables:
   - `AZURE_MYSQL_URL` = `jdbc:mysql://<servidor>.mysql.database.azure.com:3306/BD_Farmacia?useSSL=true&serverTimezone=America/Lima`
   - `AZURE_MYSQL_USERNAME` = usuario del servidor MySQL de Azure
   - `AZURE_MYSQL_PASSWORD` = contraseña del servidor MySQL de Azure
   - `SPRING_PROFILES_ACTIVE` = `azure`

### 2. Generar las credenciales de despliegue
En Azure Cloud Shell o Azure CLI local:
```bash
az ad sp create-for-rbac --name "github-actions-farmacia" \
  --role contributor \
  --scopes /subscriptions/<ID_SUSCRIPCION>/resourceGroups/<NOMBRE_GRUPO_RECURSOS> \
  --sdk-auth
```
Esto genera un JSON con las credenciales.

### 3. Configurar el secreto en GitHub
1. Ir al repositorio en GitHub → **Settings → Secrets and variables → Actions**
2. Crear un nuevo secreto llamado `AZURE_CREDENTIALS`
3. Pegar el JSON completo generado en el paso anterior

### 4. Ejecutar el despliegue
Con el secreto configurado, cualquier `push` a `main` ejecuta automáticamente:
1. Build del proyecto con Maven (`mvn clean package`)
2. Subida del artefacto `.jar` generado
3. Inicio de sesión en Azure
4. Despliegue del `.jar` en el App Service configurado

También se puede ejecutar manualmente desde la pestaña **Actions** del repositorio,
usando el botón **Run workflow** (habilitado por `workflow_dispatch` en el archivo YAML).

### 5. Verificar el despliegue
Una vez finalizado el workflow, la aplicación estará disponible en:
```
https://farmacia-saludplus-lp2.azurewebsites.net
```
La aplicación tomará automáticamente el perfil `azure` (definido en `application-azure.properties`)
gracias a la variable `SPRING_PROFILES_ACTIVE=azure` configurada en el paso 1.
