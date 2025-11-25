@echo off
setlocal

echo ============================================
echo   INICIAR APLICACION - SABOR PAISA
echo ============================================
echo.

:: Verificar que existe Tomcat
if not exist "%~dp0tomcat\bin\catalina.bat" (
    echo ERROR: No se encuentra Tomcat instalado
    echo.
    echo Por favor:
    echo 1. Ejecuta: descargar-tomcat.bat
    echo 2. O descarga Tomcat manualmente desde: https://tomcat.apache.org/download-10.cgi
    echo 3. Extrae y renombra la carpeta a "tomcat" en: %~dp0
    echo.
    pause
    exit /b 1
)

:: Verificar que existe el WAR
if not exist "%~dp0target\App_Proveedor_JPA.war" (
    echo ADVERTENCIA: No se encuentra el archivo WAR compilado
    echo.
    echo Compilando proyecto...
    call mvn clean package
    if errorlevel 1 (
        echo ERROR: La compilacion fallo
        pause
        exit /b 1
    )
)

:: Copiar WAR a webapps
echo [1/3] Desplegando aplicacion...
copy /Y "%~dp0target\App_Proveedor_JPA.war" "%~dp0tomcat\webapps\" >nul 2>&1
echo [OK] WAR copiado

:: Limpiar logs anteriores (opcional)
if exist "%~dp0tomcat\logs\catalina.out" del "%~dp0tomcat\logs\catalina.out"

:: Verificar PostgreSQL
echo.
echo [2/3] Verificando PostgreSQL...
sc query postgresql-x64-15 | find "RUNNING" >nul
if errorlevel 1 (
    echo ADVERTENCIA: PostgreSQL no esta corriendo
    echo Intentando iniciar...
    net start postgresql-x64-15 >nul 2>&1
    if errorlevel 1 (
        echo ERROR: No se pudo iniciar PostgreSQL
        echo Por favor inicialo manualmente
        echo.
    ) else (
        echo [OK] PostgreSQL iniciado
    )
) else (
    echo [OK] PostgreSQL esta corriendo
)

:: Iniciar Tomcat
echo.
echo [3/3] Iniciando Tomcat...
echo.
echo ============================================
echo   TOMCAT INICIANDO...
echo ============================================
echo.
echo La aplicacion estara disponible en:
echo   http://localhost:8080/App_Proveedor_JPA/
echo.
echo Espera 10-15 segundos para que inicie completamente...
echo.
echo Para detener Tomcat: Cierra esta ventana o presiona Ctrl+C
echo.

:: Cambiar al directorio de Tomcat y ejecutar
cd /d "%~dp0tomcat\bin"
call catalina.bat run

pause
