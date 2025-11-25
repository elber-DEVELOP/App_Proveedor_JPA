@echo off
echo ============================================
echo   EJECUTAR APP PROVEEDOR JPA - SABOR PAISA
echo ============================================
echo.

:: Verificar que el proyecto este compilado
if not exist "target\App_Proveedor_JPA.war" (
    echo [1/3] Compilando el proyecto...
    call mvn clean package
    if errorlevel 1 (
        echo ERROR: La compilacion fallo
        pause
        exit /b 1
    )
) else (
    echo [1/3] Proyecto ya compilado (target\App_Proveedor_JPA.war existe)
)

echo.
echo [2/3] Buscando servidor Tomcat...

:: Verificar si existe Tomcat en carpeta local
if exist "tomcat" (
    echo Tomcat encontrado en carpeta local
    goto :run_tomcat
)

:: Buscar Tomcat en Program Files
set TOMCAT_HOME=
for /d %%i in ("C:\Program Files\Apache Software Foundation\Tomcat*") do set TOMCAT_HOME=%%i
if defined TOMCAT_HOME goto :found_tomcat

for /d %%i in ("C:\Program Files (x86)\Apache Software Foundation\Tomcat*") do set TOMCAT_HOME=%%i
if defined TOMCAT_HOME goto :found_tomcat

:: No se encontro Tomcat
echo.
echo ============================================
echo   TOMCAT NO ENCONTRADO
echo ============================================
echo.
echo Este proyecto necesita Apache Tomcat 10 o superior para ejecutarse.
echo.
echo OPCIONES:
echo   1. Instalar Apache Tomcat manualmente desde: https://tomcat.apache.org/download-10.cgi
echo   2. Usar un IDE (Eclipse/NetBeans/IntelliJ) con servidor integrado
echo   3. Copiar el archivo WAR a tu servidor Tomcat:
echo      target\App_Proveedor_JPA.war --^> TOMCAT_HOME\webapps\
echo.
echo El archivo WAR esta listo en: target\App_Proveedor_JPA.war
echo.
pause
exit /b 1

:found_tomcat
echo Tomcat encontrado en: %TOMCAT_HOME%

:run_tomcat
echo.
echo [3/3] Desplegando aplicacion...

:: Copiar WAR a webapps de Tomcat
if defined TOMCAT_HOME (
    copy /Y "target\App_Proveedor_JPA.war" "%TOMCAT_HOME%\webapps\"
    echo.
    echo ============================================
    echo   APLICACION DESPLEGADA EXITOSAMENTE
    echo ============================================
    echo.
    echo Para acceder a la aplicacion:
    echo   1. Inicia Tomcat: %TOMCAT_HOME%\bin\startup.bat
    echo   2. Abre tu navegador en: http://localhost:8080/App_Proveedor_JPA/
    echo.
) else (
    echo.
    echo Archivo WAR generado en: target\App_Proveedor_JPA.war
    echo Copia este archivo a la carpeta webapps de tu servidor Tomcat
    echo.
)

echo.
echo NOTAS IMPORTANTES:
echo   - Asegurate de que PostgreSQL este ejecutandose en localhost:5432
echo   - Base de datos: sabor_paisa
echo   - Usuario: postgres / Contrasena: admin
echo.
pause
