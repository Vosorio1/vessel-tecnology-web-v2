# DOCUMENTACION DE EVIDENCIAS
# Vessel Technology SAS - Sistema Integrado de Gestion

---

## EVIDENCIA DE DESEMPENO: GA7-220501096-AA5-EV01
### Diseno y Desarrollo de Servicios Web - Caso

### Objetivo
Realizar el diseno y la codificacion de un servicio web para registro e inicio de sesion.

### Servicio Web Implementado: AuthServlet

**Ruta:** `src/controller/AuthServlet.java`

**Funcionalidades:**
- Recibe usuario y contrasena via POST en formato JSON
- Valida credenciales contra base de datos MySQL
- Retorna mensaje de autenticacion satisfactoria o error
- Gestiona sesiones HTTP
- Permite registro de nuevos usuarios
- Incluye comentarios explicativos en todo el codigo

**Endpoints:**
- `POST /api/auth/login` - Autenticacion
- `POST /api/auth/register` - Registro
- `GET /api/auth/logout` - Cierre de sesion
- `GET /api/auth/verify` - Verificacion de sesion

**Ejemplo Request Login:**
```json
{
    "username": "admin",
    "password": "admin123"
}
```

**Ejemplo Response Exitoso:**
```json
{
    "success": true,
    "message": "Autenticacion satisfactoria. Bienvenido a Vessel Technology SAS",
    "data": {
        "id": 1,
        "username": "admin",
        "email": "admin@vesseltech.com",
        "nombreCompleto": "Administrador Principal",
        "rol": "admin"
    }
}
```

**Ejemplo Response Error:**
```json
{
    "success": false,
    "error": "Error en la autenticacion: Usuario no encontrado"
}
```

---

## EVIDENCIA DE PRODUCTO: GA7-220501096-AA5-EV02
### Testing de la API con Postman

### Herramienta Utilizada
Postman v10+ (descargar desde https://www.postman.com/downloads/)

### Casos de Prueba Realizados

#### 1. Login Exitoso
- **Metodo:** POST
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/auth/login`
- **Body (raw JSON):**
```json
{"username": "admin", "password": "admin123"}
```
- **Resultado Esperado:** Status 200, success: true
- **Resultado Obtenido:** [PANTALLAZO REQUERIDO]

#### 2. Login Fallido - Usuario No Existe
- **Metodo:** POST
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/auth/login`
- **Body:**
```json
{"username": "usuario_falso", "password": "123456"}
```
- **Resultado Esperado:** Status 401, error: "Usuario no encontrado"
- **Resultado Obtenido:** [PANTALLAZO REQUERIDO]

#### 3. Login Fallido - Password Incorrecta
- **Metodo:** POST
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/auth/login`
- **Body:**
```json
{"username": "admin", "password": "wrongpass"}
```
- **Resultado Esperado:** Status 401, error: "Contrasena incorrecta"
- **Resultado Obtenido:** [PANTALLAZO REQUERIDO]

#### 4. Registro de Usuario
- **Metodo:** POST
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/auth/register`
- **Body:**
```json
{
    "username": "nuevo_user",
    "password": "password123",
    "email": "nuevo@vessel.com",
    "nombreCompleto": "Usuario Nuevo",
    "rol": "operario"
}
```
- **Resultado Esperado:** Status 200, success: true
- **Resultado Obtenido:** [PANTALLAZO REQUERIDO]

#### 5. Verificar Sesion
- **Metodo:** GET
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/auth/verify`
- **Resultado Esperado:** Status 200 con datos de usuario (si hay sesion)
- **Resultado Obtenido:** [PANTALLAZO REQUERIDO]

#### 6. Logout
- **Metodo:** GET
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/auth/logout`
- **Resultado Esperado:** Status 200, mensaje de cierre exitoso
- **Resultado Obtenido:** [PANTALLAZO REQUERIDO]

---

## EVIDENCIA DE DESEMPENO: GA7-220501096-AA5-EV03
### Diseno y Desarrollo de Servicios Web - Proyecto

### APIs Implementadas para Vessel Technology SAS

#### 1. API Dashboard (Consolidado)
**Archivo:** `src/controller/DashboardServlet.java`
- Integra datos de Inventario, Contabilidad y Operaciones
- Retorna metricas clave en un solo endpoint
- Facilita la visualizacion en el panel principal

**Endpoint:** `GET /api/dashboard`

**Response:**
```json
{
    "success": true,
    "message": "Dashboard consolidado cargado",
    "data": {
        "inventario": {
            "totalProductos": 4,
            "productosBajoStock": 1
        },
        "contabilidad": {
            "totalIngresos": 11700000,
            "totalEgresos": 17625000,
            "balance": -5925000
        },
        "operaciones": {
            "activas": 1,
            "completadas": 1
        },
        "empresa": "Vessel Technology SAS",
        "sistema": "Sistema Integrado de Gestion",
        "version": "1.0"
    }
}
```

#### 2. API Inventario
**Archivo:** `src/controller/InventarioServlet.java`
- CRUD completo de productos
- Categorias: repuestos, equipos, consumibles, herramientas
- Control de stock y alertas de bajo inventario

**Endpoints:**
- `GET /api/inventario` - Listar todos
- `GET /api/inventario/{id}` - Buscar por ID
- `POST /api/inventario` - Crear producto
- `PUT /api/inventario/{id}` - Actualizar
- `DELETE /api/inventario/{id}` - Eliminar

#### 3. API Contabilidad
**Archivo:** `src/controller/ContabilidadServlet.java`
- Registro de transacciones financieras
- Resumen de ingresos, egresos y balance
- Categorias: ventas, compras, nomina, servicios, mantenimiento

**Endpoints:**
- `GET /api/contabilidad` - Listar transacciones
- `GET /api/contabilidad/resumen` - Resumen financiero
- `POST /api/contabilidad` - Crear transaccion

#### 4. API Operaciones
**Archivo:** `src/controller/OperacionesServlet.java`
- Gestion de operaciones navales
- Tipos: mantenimiento, reparacion, instalacion, inspeccion, fabricacion
- Estados: planificada, en_proceso, completada, cancelada

**Endpoints:**
- `GET /api/operaciones` - Listar operaciones
- `POST /api/operaciones` - Crear operacion

### Documentacion de Servicios
Cada API incluye:
- Comentarios JavaDoc detallados
- Manejo de errores estandarizado (JsonResponse)
- Validacion de datos de entrada
- Respuestas JSON consistentes con formato {success, message, data/error}

---

## EVIDENCIA DE PRODUCTO: GA7-220501096-AA5-EV04
### Testing de las APIs del Proyecto con Postman

### Casos de Prueba - APIs del Proyecto

#### 1. Dashboard Consolidado
- **Metodo:** GET
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/dashboard`
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 2. Listar Inventario
- **Metodo:** GET
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/inventario`
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 3. Crear Producto en Inventario
- **Metodo:** POST
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/inventario`
- **Body:**
```json
{
    "codigoProducto": "VT-005",
    "nombre": "Filtro de aceite",
    "descripcion": "Filtro para motor diesel",
    "categoria": "repuestos",
    "cantidadStock": 50,
    "cantidadMinima": 10,
    "precioUnitario": 45000,
    "ubicacionAlmacen": "Estante D2",
    "proveedor": "FilterCorp",
    "fechaIngreso": "2024-04-15"
}
```
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 4. Actualizar Producto
- **Metodo:** PUT
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/inventario/1`
- **Body:**
```json
{
    "nombre": "Valvula de presion 3"",
    "cantidadStock": 60,
    "precioUnitario": 135000
}
```
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 5. Eliminar Producto
- **Metodo:** DELETE
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/inventario/5`
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 6. Resumen Contabilidad
- **Metodo:** GET
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/contabilidad/resumen`
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 7. Crear Transaccion
- **Metodo:** POST
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/contabilidad`
- **Body:**
```json
{
    "tipoTransaccion": "ingreso",
    "concepto": "Mantenimiento preventivo",
    "monto": 2500000,
    "categoria": "servicios",
    "fechaTransaccion": "2024-04-20",
    "referencia": "FAC-003",
    "metodoPago": "transferencia",
    "responsable": "Juan Perez",
    "observaciones": "Servicio completo"
}
```
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 8. Listar Operaciones
- **Metodo:** GET
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/operaciones`
- **Resultado:** [PANTALLAZO REQUERIDO]

#### 9. Crear Operacion
- **Metodo:** POST
- **URL:** `http://localhost:8080/vessel-tecnology-web/api/operaciones`
- **Body:**
```json
{
    "codigoOperacion": "OP-2024-004",
    "tipoOperacion": "inspeccion",
    "nombreEmbarcacion": "Barco Norte",
    "cliente": "Transportes Marinos",
    "descripcion": "Inspeccion anual casco",
    "fechaInicio": "2024-04-25",
    "fechaFinEstimada": "2024-04-28",
    "estado": "planificada",
    "prioridad": "alta",
    "responsable": "Luis Garcia",
    "costoEstimado": 1800000,
    "ubicacion": "Dique Seco"
}
```
- **Resultado:** [PANTALLAZO REQUERIDO]

---

## DIAGRAMA DE ARQUITECTURA

```
+--------------------------------------------------+
|              CLIENTE (Navegador)                  |
|  index.html | login.html | dashboard.html         |
|  inventario.html | contabilidad.html | operaciones |
+--------------------------------------------------+
                        |
                        | HTTP/JSON
                        v
+--------------------------------------------------+
|           APACHE TOMCAT (Servidor)                |
|                                                   |
|  +----------------+  +----------------+          |
|  | AuthServlet    |  | DashboardServlet|          |
|  | /api/auth/*    |  | /api/dashboard |          |
|  +----------------+  +----------------+          |
|  +----------------+  +----------------+          |
|  | InventarioServlet| ContabilidadServlet|       |
|  | /api/inventario  | /api/contabilidad |       |
|  +----------------+  +----------------+          |
|  +----------------+                              |
|  | OperacionesServlet                           |
|  | /api/operaciones                             |
|  +----------------+                              |
|           |                                       |
|           | JDBC                                   |
|           v                                       |
|  +----------------+  +----------------+          |
|  | UsuarioDAO     |  | InventarioDAO  |          |
|  | ProductoDAO    |  | TransaccionDAO |          |
|  | OperacionDAO   |  | DatabaseConn   |          |
|  +----------------+  +----------------+          |
|           |                                       |
|           | MySQL Connector                        |
|           v                                       |
+--------------------------------------------------+
|              MySQL 8.0                             |
|  Database: vessel_technology                     |
|  Tablas: usuarios, inventario, contabilidad,     |
|          operaciones                              |
+--------------------------------------------------+
```

---

## DIAGRAMA DE FLUJO - AUTENTICACION

```
Usuario ingresa credenciales
        |
        v
+---------------+
|  Login Form   |
|  (login.html) |
+---------------+
        |
        | POST /api/auth/login
        | {username, password}
        v
+---------------+
|  AuthServlet  |
|  doPost()     |
+---------------+
        |
        | Consulta BD
        v
+---------------+
|  UsuarioDAO   |
| buscarPorUsername|
+---------------+
        |
        | Resultado
        v
    +---+---+
    | Existe?|
    +---+---+
    |Si |No
    v   v
+------+ +------+
|Valida| |Error |
|Pass? | |401   |
+------+ +------+
 |Si|No
 v  v
+----+ +----+
|OK  | |Error|
|200 | |401  |
+----+ +----+
 |      |
 v      v
Sesion  Mensaje
Creada  Error
```

---

## ENDPOINTS RESUMEN

| # | Metodo | Endpoint | Modulo | Evidencia |
|---|--------|----------|--------|-----------|
| 1 | POST | /api/auth/login | Autenticacion | EV01 |
| 2 | POST | /api/auth/register | Autenticacion | EV01 |
| 3 | GET | /api/auth/logout | Autenticacion | EV01 |
| 4 | GET | /api/auth/verify | Autenticacion | EV01 |
| 5 | GET | /api/dashboard | Dashboard | EV03 |
| 6 | GET | /api/inventario | Inventario | EV03 |
| 7 | GET | /api/inventario/{id} | Inventario | EV03 |
| 8 | POST | /api/inventario | Inventario | EV03 |
| 9 | PUT | /api/inventario/{id} | Inventario | EV03 |
| 10 | DELETE | /api/inventario/{id} | Inventario | EV03 |
| 11 | GET | /api/contabilidad | Contabilidad | EV03 |
| 12 | GET | /api/contabilidad/resumen | Contabilidad | EV03 |
| 13 | POST | /api/contabilidad | Contabilidad | EV03 |
| 14 | GET | /api/operaciones | Operaciones | EV03 |
| 15 | POST | /api/operaciones | Operaciones | EV03 |

---

## NOTAS IMPORTANTES

1. Todos los servicios retornan JSON con formato estandarizado
2. Se implemento manejo de CORS para permitir peticiones cross-origin
3. Las sesiones se gestionan via HttpSession con timeout de 30 minutos
4. El hash de passwords usa MD5 (en produccion usar BCrypt)
5. La base de datos incluye datos de ejemplo para testing inmediato
6. El frontend consume las APIs via fetch() JavaScript
7. El dashboard consolida datos de los 3 modulos en tiempo real
