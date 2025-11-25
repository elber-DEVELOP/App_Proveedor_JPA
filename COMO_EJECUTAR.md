# 🚀 GUÍA RÁPIDA: EJECUTAR APP PROVEEDOR JPA

## ✅ ESTADO ACTUAL
- ✔️ Proyecto compilado exitosamente
- ✔️ Archivo WAR generado: `target\App_Proveedor_JPA.war`

## 🎯 OPCIONES PARA EJECUTAR LA APLICACIÓN

### **OPCIÓN 1: Descargar e Instalar Apache Tomcat (Recomendado)**

#### Paso 1: Descargar Tomcat 10
1. Visita: https://tomcat.apache.org/download-10.cgi
2. Descarga: "32-bit/64-bit Windows Service Installer" (apache-tomcat-10.x.x.exe)
3. Instala en la ubicación predeterminada o personalizada

#### Paso 2: Desplegar la aplicación
```cmd
# Copia el archivo WAR a la carpeta webapps de Tomcat
copy "D:\persistencia y datos transaccionales\App_Proveedor_JPA\target\App_Proveedor_JPA.war" "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\"
```

#### Paso 3: Iniciar Tomcat
- Windows Service: Buscar "Monitor Tomcat" en el menú inicio y dar Start
- O ejecutar: `C:\Program Files\Apache Software Foundation\Tomcat 10.1\bin\startup.bat`

#### Paso 4: Abrir en el navegador
```
http://localhost:8080/App_Proveedor_JPA/
```

---

### **OPCIÓN 2: Usar Eclipse IDE (Si lo tienes instalado)**

1. Importar el proyecto en Eclipse:
   - File → Import → Maven → Existing Maven Projects
   - Seleccionar: `D:\persistencia y datos transaccionales\App_Proveedor_JPA`

2. Configurar servidor Tomcat en Eclipse:
   - Window → Preferences → Server → Runtime Environments
   - Add → Apache Tomcat v10.1
   - Especificar la ruta de instalación de Tomcat

3. Ejecutar:
   - Click derecho en el proyecto → Run As → Run on Server
   - Seleccionar Tomcat 10

---

### **OPCIÓN 3: Usar NetBeans IDE (Si lo tienes instalado)**

1. Abrir proyecto:
   - File → Open Project
   - Seleccionar: `D:\persistencia y datos transaccionales\App_Proveedor_JPA`

2. NetBeans detectará automáticamente que es un proyecto Maven

3. Ejecutar:
   - Click derecho en el proyecto → Run
   - NetBeans usará su servidor integrado (GlassFish)

---

### **OPCIÓN 4: Descargar Tomcat Portable (Sin instalación)**

```cmd
# 1. Descargar Tomcat ZIP desde:
https://tomcat.apache.org/download-10.cgi
# Buscar: "64-bit Windows zip"

# 2. Extraer en cualquier carpeta, por ejemplo:
D:\Tomcat-10

# 3. Copiar el WAR
copy "D:\persistencia y datos transaccionales\App_Proveedor_JPA\target\App_Proveedor_JPA.war" "D:\Tomcat-10\webapps\"

# 4. Iniciar Tomcat
cd D:\Tomcat-10\bin
startup.bat

# 5. Abrir navegador
start http://localhost:8080/App_Proveedor_JPA/
```

---

## ⚠️ REQUISITOS PREVIOS

### 1. PostgreSQL debe estar ejecutándose
```cmd
# Verificar si PostgreSQL está corriendo
sc query postgresql-x64-16
```

### 2. Base de datos configurada
- Base de datos: `sabor_paisa`
- Usuario: `postgres`
- Contraseña: `admin`
- Puerto: `5432`

### 3. Restaurar backup (si no lo has hecho)
```cmd
psql -U postgres -d sabor_paisa -f "D:\persistencia y datos transaccionales\App_Proveedor_JPA\backup_sabor_paisa.sql"
```

---

## 🔧 SOLUCIÓN DE PROBLEMAS

### Si el puerto 8080 está ocupado:
```cmd
# Ver qué está usando el puerto 8080
netstat -ano | findstr :8080

# Cambiar puerto en Tomcat:
# Editar: TOMCAT_HOME\conf\server.xml
# Buscar: <Connector port="8080"
# Cambiar a: <Connector port="8081"
```

### Si PostgreSQL no está corriendo:
```cmd
# Iniciar servicio PostgreSQL
net start postgresql-x64-16
```

### Si hay error de conexión a la BD:
- Verificar credenciales en: `src\main\resources\META-INF\persistence.xml`
- Usuario actual: `postgres`
- Contraseña actual: `admin`

---

## 📁 ARCHIVOS IMPORTANTES

- **WAR compilado**: `target\App_Proveedor_JPA.war`
- **Backup BD**: `backup_sabor_paisa.sql`
- **Configuración JPA**: `src\main\resources\META-INF\persistence.xml`

---

## 🎉 UNA VEZ EJECUTADO

La aplicación estará disponible en:
```
http://localhost:8080/App_Proveedor_JPA/
```

Podrás:
- ➕ Crear nuevos proveedores
- 📋 Listar todos los proveedores
- ✏️ Editar proveedores existentes
- 🗑️ Eliminar proveedores
- 🔍 Buscar proveedores por nombre

---

**¿Necesitas ayuda adicional?** Consulta el archivo `INSTALACION.md` para más detalles.
