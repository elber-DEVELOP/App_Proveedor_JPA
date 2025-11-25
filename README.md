# App Proveedor JPA - Sabor Paisa

## 📋 Descripción del Proyecto

Aplicación Web Java EE con JPA (Java Persistence API) para la gestión de proveedores del sistema Sabor Paisa. Este proyecto implementa operaciones CRUD completas con una interfaz profesional y elegante.

## 🎯 Características Principales

- ✅ **Operaciones CRUD completas** para la entidad Proveedor
  - **CREATE**: Crear nuevos proveedores
  - **READ**: Listar y buscar proveedores
  - **UPDATE**: Editar proveedores existentes
  - **DELETE**: Eliminar proveedores

- 🏗️ **Arquitectura Java EE**
  - Entidades JPA con anotaciones
  - EJB Session Facade
  - Servlets para control de peticiones
  - JSP con JSTL para la vista

- 🎨 **Interfaz Moderna**
  - Diseño responsive
  - Colores profesionales
  - Animaciones suaves
  - Mensajes de confirmación

## 🛠️ Tecnologías Utilizadas

- **Java 17** (JavaSE-17 LTS)
- **Jakarta EE 9.1**
- **JPA 3.0** (Java Persistence API)
- **EclipseLink 3.0.2** (Proveedor JPA)
- **PostgreSQL 42.6.0** (Base de datos)
- **Servlet API 5.0**
- **JSTL 2.0**
- **Maven** (Gestión de dependencias)
- **CSS3** (Estilos)

## 📂 Estructura del Proyecto

```
App_Proveedor_JPA/
├── src/main/
│   ├── java/com/saborpaisa/
│   │   ├── entities/
│   │   │   └── Proveedor.java          # Entidad JPA
│   │   ├── ejb/
│   │   │   ├── AbstractFacade.java     # Clase abstracta CRUD
│   │   │   └── ProveedorFacade.java    # EJB Session Facade
│   │   └── servlets/
│   │       └── ProveedorServlet.java   # Controlador Servlet
│   ├── resources/META-INF/
│   │   └── persistence.xml             # Configuración JPA
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml                 # Descriptor de despliegue
│       ├── css/
│       │   └── styles.css              # Estilos CSS
│       ├── index.jsp                   # Vista principal
│       └── error.jsp                   # Página de error
├── backup_sabor_paisa.sql              # Backup de la BD
├── pom.xml                             # Configuración Maven
└── README.md                           # Este archivo
```

## ⚙️ Configuración del Proyecto

### 1. Requisitos Previos

- JDK 17 o superior
- PostgreSQL 12 o superior
- Servidor de aplicaciones (Apache Tomcat 10+ / Payara / GlassFish)
- Maven 3.6+

### 2. Configuración de la Base de Datos

```sql
-- Ejecutar el archivo backup_sabor_paisa.sql
psql -U postgres -f backup_sabor_paisa.sql
```

O importar manualmente:
1. Crear base de datos `sabor_paisa`
2. Ejecutar el script SQL incluido

### 3. Configurar persistence.xml

Editar `src/main/resources/META-INF/persistence.xml`:

```xml
<property name="javax.persistence.jdbc.url" value="jdbc:postgresql://localhost:5432/sabor_paisa"/>
<property name="javax.persistence.jdbc.user" value="postgres"/>
<property name="javax.persistence.jdbc.password" value="TU_CONTRASEÑA"/>
```

### 4. Compilar el Proyecto

```bash
mvn clean package
```

### 5. Desplegar en el Servidor

1. Copiar el archivo `App_Proveedor_JPA.war` generado en `target/`
2. Desplegar en el servidor de aplicaciones
3. Acceder a: `http://localhost:8080/App_Proveedor_JPA/`

## 🎮 Uso de la Aplicación

### Crear Proveedor (INSERT)
1. Completar el formulario en el panel lateral izquierdo
2. Los campos obligatorios están marcados con *
3. Click en "➕ Crear Proveedor"

### Listar Proveedores (SELECT)
- La tabla principal muestra todos los proveedores
- Información: ID, Nombre, NIT, Teléfono, Dirección

### Editar Proveedor (UPDATE)
1. Click en el ícono ✏️ de la fila del proveedor
2. El formulario se cargará con los datos actuales
3. Modificar campos necesarios
4. Click en "💾 Actualizar Proveedor"

### Eliminar Proveedor (DELETE)
1. Click en el ícono 🗑️ de la fila del proveedor
2. Confirmar la eliminación en el diálogo
3. El registro será eliminado permanentemente

### Buscar Proveedores
1. Usar el campo de búsqueda en el panel lateral
2. Ingresar nombre del proveedor (búsqueda parcial)
3. Click en "Buscar"
4. Ver resultados filtrados

## 📊 Modelo de Datos

### Tabla PROVEEDOR

| Campo          | Tipo         | Descripción                    |
|----------------|--------------|--------------------------------|
| ID_PROVEEDOR   | SERIAL (PK)  | Identificador único            |
| NOMBRE         | VARCHAR(100) | Nombre del proveedor *         |
| NIT            | VARCHAR(20)  | NIT único del proveedor        |
| TELEFONO       | VARCHAR(15)  | Número de contacto             |
| DIRECCION      | VARCHAR(150) | Dirección física               |

*Campo obligatorio

## 🎨 Características de la Interfaz

- **Diseño Responsive**: Adaptable a dispositivos móviles
- **Gradientes Modernos**: Colores profesionales
- **Animaciones Suaves**: Transiciones elegantes
- **Mensajes Interactivos**: Alertas de éxito/error
- **Validaciones en Tiempo Real**: Feedback instantáneo
- **Tabla Interactiva**: Hover effects y badges

## 🔒 Validaciones Implementadas

- ✅ Nombre del proveedor es obligatorio
- ✅ NIT único (no se permite duplicados)
- ✅ Longitud máxima de campos respetada
- ✅ Confirmación antes de eliminar
- ✅ Manejo de errores con mensajes descriptivos

## 📦 Dependencias Maven

```xml
<!-- Jakarta EE API -->
<dependency>
    <groupId>jakarta.platform</groupId>
    <artifactId>jakarta.jakartaee-api</artifactId>
    <version>9.1.0</version>
</dependency>

<!-- JPA API -->
<dependency>
    <groupId>jakarta.persistence</groupId>
    <artifactId>jakarta.persistence-api</artifactId>
    <version>3.0.0</version>
</dependency>

<!-- EclipseLink (JPA Provider) -->
<dependency>
    <groupId>org.eclipse.persistence</groupId>
    <artifactId>eclipselink</artifactId>
    <version>3.0.2</version>
</dependency>

<!-- PostgreSQL Driver -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.6.0</version>
</dependency>
```

## 🐛 Solución de Problemas

### Error de conexión a la base de datos
- Verificar que PostgreSQL esté ejecutándose
- Confirmar credenciales en `persistence.xml`
- Verificar que la base de datos `sabor_paisa` exista

### Error 404 - Página no encontrada
- Verificar que el contexto sea `/App_Proveedor_JPA/`
- Revisar que el WAR esté correctamente desplegado

### Errores de JPA
- Verificar que el driver PostgreSQL esté en el classpath
- Confirmar que las tablas existan en la BD
- Revisar logs del servidor de aplicaciones

## 📝 Notas Importantes

1. **Backup de BD**: El archivo `backup_sabor_paisa.sql` contiene la estructura completa y datos de ejemplo
2. **Configuración JPA**: Ajustar credenciales de PostgreSQL según tu entorno
3. **Servidor**: Compatible con servidores Jakarta EE 9+
4. **Encoding**: Proyecto configurado con UTF-8

## 👨‍💻 Autor

**Sistema Sabor Paisa**  
Evidencia de Aprendizaje 2 - Unidad 2  
Aplicación con JPA

## 📄 Licencia

Proyecto académico - Universidad

---

## 🎥 Video Demostrativo

El video explicativo debe incluir:
1. ✅ Demostración de operación INSERT (Crear proveedor)
2. ✅ Demostración de operación SELECT (Listar proveedores)
3. ✅ Demostración de operación UPDATE (Editar proveedor)
4. ✅ Demostración de operación DELETE (Eliminar proveedor)
5. ✅ Explicación de la estructura del proyecto
6. ✅ Revisión del código (Entidad, EJB, Servlet, JSP)
7. ✅ Conexión con la base de datos PostgreSQL

---

**¡Proyecto completado exitosamente! 🎉**
