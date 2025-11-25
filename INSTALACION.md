# ==========================================
# GUÍA DE INSTALACIÓN Y CONFIGURACIÓN
# App Proveedor JPA - Sabor Paisa
# ==========================================

## 🚀 PASOS PARA EJECUTAR EL PROYECTO

### 1️⃣ CONFIGURAR BASE DE DATOS POSTGRESQL

# Opción A: Desde línea de comandos
psql -U postgres
CREATE DATABASE sabor_paisa;
\c sabor_paisa
\i backup_sabor_paisa.sql

# Opción B: Desde pgAdmin
# 1. Abrir pgAdmin
# 2. Crear nueva base de datos "sabor_paisa"
# 3. Click derecho > Query Tool
# 4. Abrir archivo backup_sabor_paisa.sql
# 5. Ejecutar (F5)

### 2️⃣ CONFIGURAR PERSISTENCE.XML

# Editar: src/main/resources/META-INF/persistence.xml
# Modificar las siguientes líneas según tu configuración:

<property name="javax.persistence.jdbc.url" 
          value="jdbc:postgresql://localhost:5432/sabor_paisa"/>
<property name="javax.persistence.jdbc.user" 
          value="postgres"/>
<property name="javax.persistence.jdbc.password" 
          value="TU_CONTRASEÑA_AQUI"/>

### 3️⃣ COMPILAR EL PROYECTO

# Desde la raíz del proyecto (donde está pom.xml):
mvn clean install

# O si usas el wrapper de Maven:
./mvnw clean install

# O desde tu IDE (Eclipse, IntelliJ, NetBeans):
# Click derecho en el proyecto > Maven > Update Project
# Luego: Run As > Maven build... > Goals: clean install

### 4️⃣ DESPLEGAR EN SERVIDOR

## Apache Tomcat 10+
# 1. Copiar el archivo target/App_Proveedor_JPA.war
# 2. Pegar en la carpeta webapps/ de Tomcat
# 3. Iniciar Tomcat
# 4. Acceder a: http://localhost:8080/App_Proveedor_JPA/

## GlassFish / Payara
# 1. Abrir la consola de administración
# 2. Applications > Deploy
# 3. Seleccionar el archivo .war
# 4. Deploy
# 5. Acceder a: http://localhost:8080/App_Proveedor_JPA/

## WildFly
# 1. Copiar el .war a standalone/deployments/
# 2. Iniciar WildFly
# 3. Acceder a: http://localhost:8080/App_Proveedor_JPA/

### 5️⃣ VERIFICAR INSTALACIÓN

# Abrir navegador y navegar a:
http://localhost:8080/App_Proveedor_JPA/

# Deberías ver:
# - La interfaz de gestión de proveedores
# - Lista de 5 proveedores de ejemplo
# - Formulario para crear nuevos proveedores

## ==========================================
## ⚙️ CONFIGURACIÓN DE SERVIDOR DE APLICACIONES
## ==========================================

### Para Apache Tomcat 10.x

# 1. Descargar PostgreSQL JDBC Driver
# https://jdbc.postgresql.org/download.html
# Copiar postgresql-42.6.0.jar a: TOMCAT_HOME/lib/

# 2. Configurar Resource en context.xml (opcional)
# Editar: TOMCAT_HOME/conf/context.xml

<Resource name="jdbc/SaborPaisaDS"
          auth="Container"
          type="javax.sql.DataSource"
          maxTotal="20"
          maxIdle="10"
          maxWaitMillis="10000"
          username="postgres"
          password="TU_CONTRASEÑA"
          driverClassName="org.postgresql.Driver"
          url="jdbc:postgresql://localhost:5432/sabor_paisa"/>

### Para GlassFish / Payara

# 1. Agregar PostgreSQL Driver
# - Admin Console > Resources > JDBC > JDBC Connection Pools
# - New > Pool Name: SaborPaisaPool
# - Resource Type: javax.sql.DataSource
# - Database Driver Vendor: PostgreSQL
# - Configurar propiedades de conexión

# 2. Crear JDBC Resource
# - Resources > JDBC > JDBC Resources
# - New > JNDI Name: jdbc/SaborPaisaDS
# - Pool Name: SaborPaisaPool

## ==========================================
## 🧪 PRUEBAS DE FUNCIONALIDAD
## ==========================================

### Probar Operación INSERT (Crear)
1. Completar formulario con datos de prueba:
   - Nombre: "Proveedor de Prueba"
   - NIT: "999888777-6"
   - Teléfono: "6041112233"
   - Dirección: "Calle Test #1-23"
2. Click en "Crear Proveedor"
3. Verificar mensaje de éxito
4. Confirmar que aparece en la tabla

### Probar Operación SELECT (Listar)
1. Verificar que se muestren todos los proveedores
2. Comprobar que los datos se visualicen correctamente
3. Verificar paginación (si hay más de 10 registros)

### Probar Operación UPDATE (Editar)
1. Click en ícono ✏️ de un proveedor
2. Modificar el nombre a "Proveedor Editado"
3. Click en "Actualizar Proveedor"
4. Verificar mensaje de éxito
5. Confirmar cambios en la tabla

### Probar Operación DELETE (Eliminar)
1. Click en ícono 🗑️ de un proveedor
2. Confirmar en el diálogo de alerta
3. Verificar mensaje de éxito
4. Confirmar que desapareció de la tabla

### Probar Búsqueda
1. Ingresar "Carne" en el campo de búsqueda
2. Click en "Buscar"
3. Verificar que aparezca "DistriCarne S.A."
4. Click en "Ver todos" para limpiar búsqueda

## ==========================================
## 🐛 SOLUCIÓN DE PROBLEMAS COMUNES
## ==========================================

### ERROR: "No suitable driver found"
SOLUCIÓN:
- Verificar que postgresql-42.6.0.jar esté en el classpath
- Reiniciar el servidor de aplicaciones

### ERROR: "Connection refused"
SOLUCIÓN:
- Verificar que PostgreSQL esté ejecutándose:
  Windows: services.msc > postgresql
  Linux: sudo systemctl status postgresql
- Verificar puerto 5432 esté abierto
- Confirmar credenciales en persistence.xml

### ERROR: "Table proveedor doesn't exist"
SOLUCIÓN:
- Ejecutar el script backup_sabor_paisa.sql
- Verificar que se conectó a la BD correcta
- Revisar el schema (debe ser 'public')

### ERROR: "HTTP Status 404"
SOLUCIÓN:
- Verificar que el .war esté desplegado correctamente
- Confirmar que el contexto sea /App_Proveedor_JPA/
- Revisar logs del servidor: TOMCAT_HOME/logs/catalina.out

### ERROR: "Persistence unit not found"
SOLUCIÓN:
- Verificar que persistence.xml esté en:
  src/main/resources/META-INF/
- Confirmar que el nombre sea "SaborPaisaPU"
- Recompilar con: mvn clean package

### ERROR: "Constraint violation - duplicate key"
SOLUCIÓN:
- El NIT ingresado ya existe en la base de datos
- Usar un NIT diferente o editar el registro existente

## ==========================================
## 📊 VERIFICACIÓN DE BASE DE DATOS
## ==========================================

-- Verificar que la tabla existe
SELECT table_name 
FROM information_schema.tables 
WHERE table_name = 'proveedor';

-- Contar proveedores
SELECT COUNT(*) FROM proveedor;

-- Listar todos los proveedores
SELECT * FROM proveedor ORDER BY id_proveedor;

-- Verificar estructura de la tabla
\d proveedor

-- Ver los últimos 5 proveedores creados
SELECT * FROM proveedor 
ORDER BY id_proveedor DESC 
LIMIT 5;

## ==========================================
## 📝 CHECKLIST DE ENTREGA
## ==========================================

✅ BACKUP DE BASE DE DATOS (20 puntos)
   [ ] Archivo backup_sabor_paisa.sql incluido
   [ ] Contiene estructura de todas las tablas
   [ ] Incluye datos de ejemplo
   [ ] Se puede restaurar correctamente

✅ PROYECTO JAVA WEB (50 puntos)
   [ ] Entidad JPA Proveedor con anotaciones
   [ ] EJB ProveedorFacade con operaciones CRUD
   [ ] AbstractFacade para reutilización
   [ ] ProveedorServlet para control
   [ ] Interfaz JSP profesional y funcional
   [ ] Estilos CSS elegantes
   [ ] Operación INSERT funcionando
   [ ] Operación SELECT funcionando
   [ ] Operación UPDATE funcionando
   [ ] Operación DELETE funcionando
   [ ] Validaciones implementadas
   [ ] Manejo de errores
   [ ] persistence.xml configurado
   [ ] web.xml configurado
   [ ] pom.xml con todas las dependencias
   [ ] README.md con documentación

✅ VIDEO EXPLICATIVO (30 puntos)
   [ ] Demostración de operación CREATE
   [ ] Demostración de operación READ
   [ ] Demostración de operación UPDATE
   [ ] Demostración de operación DELETE
   [ ] Explicación de la estructura de paquetes
   [ ] Revisión del código de la Entidad
   [ ] Revisión del código del EJB
   [ ] Revisión del código del Servlet
   [ ] Revisión de la interfaz JSP
   [ ] Explicación de la conexión JPA
   [ ] Demostración de validaciones
   [ ] Prueba de manejo de errores

## ==========================================
## 🎯 CRITERIOS DE EVALUACIÓN CUMPLIDOS
## ==========================================

✅ Mapeo BD (30 puntos)
   - Mapeo idóneo de la tabla PROVEEDOR
   - Anotaciones JPA correctas
   - Paquetes organizados (entities, ejb, servlets)
   - Named Queries definidas
   - Relaciones bien definidas

✅ Construcción de Servlet (30 puntos)
   - ProveedorServlet completo
   - Maneja todas las operaciones CRUD
   - Validaciones implementadas
   - Manejo de errores robusto
   - Redirecciones correctas

✅ Archivos EJB (30 puntos)
   - ProveedorFacade implementado
   - AbstractFacade para reutilización
   - Anotación @Stateless correcta
   - Métodos CRUD completos
   - Métodos de búsqueda adicionales
   - Inyección de EntityManager

✅ Puntualidad y entrega (10 puntos)
   - Todos los archivos incluidos
   - Documentación completa
   - Proyecto funcional

## ==========================================
## 📞 CONTACTO Y SOPORTE
## ==========================================

Para dudas o problemas con el proyecto:
1. Revisar esta guía completamente
2. Consultar los logs del servidor
3. Verificar la documentación de JPA/Jakarta EE
4. Revisar el código comentado en el proyecto

---
PROYECTO DESARROLLADO CON:
- Java 17
- Jakarta EE 9.1
- JPA 3.0
- PostgreSQL
- Maven

¡Buena suerte con la entrega! 🚀
