# VESSEL TECHNOLOGY SAS - Sistema Integrado de Gestion

## Evidencias Consolidadas: AA5-EV01, EV02, EV03, EV04

---

## DESCRIPCION DEL PROYECTO

Sistema web integrado para la empresa **Vessel Technology SAS**, especializada en servicios navales, que consolida los modulos de:

- **Inventario**: Gestion de productos, repuestos y equipos
- **Contabilidad**: Control financiero, transacciones y balance
- **Operaciones**: Mantenimiento, reparacion e instalaciones navales
- **Dashboard**: Panel consolidado con metricas de todos los modulos

---

## ESTRUCTURA DEL PROYECTO

```
vessel-tecnology-web/
├── src/
│   ├── controller/
│   │   ├── AuthServlet.java          # API Autenticacion (EV01)
│   │   ├── InventarioServlet.java    # API Inventario (EV03)
│   │   ├── ContabilidadServlet.java  # API Contabilidad (EV03)
│   │   ├── OperacionesServlet.java   # API Operaciones (EV03)
│   │   └── DashboardServlet.java     # API Dashboard consolidado (EV03)
│   ├── dao/
│   │   ├── UsuarioDAO.java
│   │   ├── InventarioDAO.java
│   │   ├── ContabilidadDAO.java
│   │   └── OperacionesDAO.java
│   ├── model/
│   │   ├── Usuario.java
│   │   ├── Producto.java
│   │   ├── Transaccion.java
│   │   └── Operacion.java
│   └── util/
│       ├── DatabaseConnection.java
│       └── JsonResponse.java
├── webapp/
│   ├── index.html          # Pagina principal
│   ├── login.html          # Login con API REST
│   ├── dashboard.html      # Panel consolidado
│   ├── inventario.html     # Modulo inventario
│   ├── contabilidad.html   # Modulo contabilidad
│   ├── operaciones.html    # Modulo operaciones
│   ├── css/
│   │   └── style.css       # Estilos completos
│   └── WEB-INF/
│       └── web.xml         # Configuracion
├── database/
│   └── vessel_technology.sql  # Script BD completo
├── postman/
│   └── Vessel_Tech_API.postman_collection.json  # Testing (EV02/EV04)
└── lib/
    ├── mysql-connector-j-9.6.0.jar  # Driver MySQL
    ├── jakarta.servlet-api.jar      # Servlet API
    └── gson-2.10.1.jar              # JSON (descargar)
```

---

## REQUISITOS

1. **Java JDK 11+** instalado
2. **Apache Tomcat 9+** configurado en VSCode
3. **MySQL 8.0+** instalado y corriendo
4. **VSCode** con extensiones:
   - Extension Pack for Java
   - Community Server Connector (para Tomcat)
5. **Postman** instalado (para testing EV02/EV04)
6. **Gson 2.10.1** JAR (descargar de https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar)

---

## PASO A PASO PARA INSTALAR

### Paso 1: Configurar Base de Datos

1. Abrir MySQL Workbench o terminal MySQL
2. Ejecutar el script: `database/vessel_technology.sql`
3. Verificar que se creo la BD `vessel_technology` con tablas y datos de ejemplo

### Paso 2: Configurar Proyecto en VSCode

1. Copiar todos los archivos a tu carpeta `D:\Proyectos\vessel-tecnology-web`
2. Colocar `gson-2.10.1.jar` en la carpeta `lib/`
3. Configurar `DatabaseConnection.java` con tus credenciales MySQL

### Paso 3: Compilar y Desplegar

1. En VSCode, clic derecho en el proyecto -> "Build"
2. Iniciar servidor Tomcat desde Community Server Connector
3. Acceder a: `http://localhost:8080/vessel-tecnology-web/`

### Paso 4: Probar Login

- Usuario: `admin`
- Password: `admin123`

---

## ENDPOINTS DE LAS APIs

### EV01 - Autenticacion
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | /api/auth/login | Iniciar sesion |
| POST | /api/auth/register | Registrar usuario |
| GET | /api/auth/logout | Cerrar sesion |
| GET | /api/auth/verify | Verificar sesion |

### EV03 - APIs del Proyecto
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | /api/dashboard | Resumen consolidado |
| GET | /api/inventario | Listar productos |
| GET | /api/inventario/{id} | Buscar producto |
| POST | /api/inventario | Crear producto |
| PUT | /api/inventario/{id} | Actualizar producto |
| DELETE | /api/inventario/{id} | Eliminar producto |
| GET | /api/contabilidad | Listar transacciones |
| GET | /api/contabilidad/resumen | Resumen financiero |
| POST | /api/contabilidad | Crear transaccion |
| GET | /api/operaciones | Listar operaciones |
| POST | /api/operaciones | Crear operacion |

---

## TESTING CON POSTMAN (EV02 y EV04)

1. Abrir Postman
2. Importar archivo: `postman/Vessel_Tech_API.postman_collection.json`
3. Ejecutar cada request verificando respuestas JSON
4. Documentar con pantallazos los resultados
5. Para video: grabar pantalla mostrando testing completo

---

## VERSIONAMIENTO (Git)

```bash
cd D:\Proyectos\vessel-tecnology-web
git init
git add .
git commit -m "Version inicial - APIs Vessel Technology SAS"
git remote add origin https://github.com/tuusuario/vessel-tecnology-web.git
git push -u origin main
```

---

## AUTOR

Programador - Vessel Technology SAS
Evidencias: GA7-220501096-AA5-EV01 al EV04
