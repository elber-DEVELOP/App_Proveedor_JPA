@echo off
setlocal enabledelayedexpansion

echo ============================================
echo   INSTALADOR AUTOMATICO DE APACHE TOMCAT
echo ============================================
echo.

:: Configuración
set TOMCAT_VERSION=10.1.33
set TOMCAT_URL=https://downloads.apache.org/tomcat/tomcat-10/v%TOMCAT_VERSION%/bin/apache-tomcat-%TOMCAT_VERSION%-windows-x64.zip
set INSTALL_DIR=%~dp0tomcat
set TOMCAT_ZIP=%TEMP%\apache-tomcat-%TOMCAT_VERSION%.zip

echo [1/5] Descargando Apache Tomcat %TOMCAT_VERSION%...
echo URL: %TOMCAT_URL%
echo.

:: Usar PowerShell para descargar
powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; $ProgressPreference = 'SilentlyContinue'; Invoke-WebRequest -Uri '%TOMCAT_URL%' -OutFile '%TOMCAT_ZIP%'}"

if not exist "%TOMCAT_ZIP%" (
    echo ERROR: No se pudo descargar Tomcat
    echo.
    echo Intentando URL alternativa...
    set TOMCAT_URL=https://archive.apache.org/dist/tomcat/tomcat-10/v%TOMCAT_VERSION%/bin/apache-tomcat-%TOMCAT_VERSION%-windows-x64.zip
    powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri '%TOMCAT_URL%' -OutFile '%TOMCAT_ZIP%'}"
)

if not exist "%TOMCAT_ZIP%" (
    echo ERROR: Descarga fallida. Por favor descarga manualmente desde:
    echo https://tomcat.apache.org/download-10.cgi
    pause
    exit /b 1
)

echo [OK] Descarga completada
echo.

echo [2/5] Extrayendo archivos...
if exist "%INSTALL_DIR%" (
    echo Eliminando instalacion anterior...
    rmdir /s /q "%INSTALL_DIR%"
)

:: Extraer con PowerShell
powershell -Command "& {Expand-Archive -Path '%TOMCAT_ZIP%' -DestinationPath '%~dp0' -Force}"

:: Renombrar carpeta
for /d %%i in ("%~dp0apache-tomcat-*") do (
    move "%%i" "%INSTALL_DIR%" >nul 2>&1
)

if not exist "%INSTALL_DIR%" (
    echo ERROR: No se pudo extraer Tomcat
    pause
    exit /b 1
)

echo [OK] Extraccion completada
echo.

echo [3/5] Configurando permisos...
:: Hacer ejecutables los scripts .bat
attrib -r "%INSTALL_DIR%\bin\*.bat" >nul 2>&1

echo [OK] Permisos configurados
echo.

echo [4/5] Desplegando aplicacion...
:: Copiar el WAR
copy /Y "%~dp0target\App_Proveedor_JPA.war" "%INSTALL_DIR%\webapps\" >nul 2>&1

if errorlevel 1 (
    echo ADVERTENCIA: No se pudo copiar el WAR. Asegurate de compilar primero con: mvn clean package
) else (
    echo [OK] Aplicacion copiada a webapps
)
echo.

echo [5/5] Iniciando Tomcat...
echo.

:: Iniciar Tomcat
start "Apache Tomcat" "%INSTALL_DIR%\bin\catalina.bat" run

echo.
echo ============================================
echo   TOMCAT INSTALADO E INICIADO
echo ============================================
echo.
echo Ubicacion: %INSTALL_DIR%
echo.
echo La aplicacion estara disponible en:
echo   http://localhost:8080/App_Proveedor_JPA/
echo.
echo Espera unos 10-15 segundos para que Tomcat inicie completamente...
echo.

:: Esperar un momento
timeout /t 10 /nobreak >nul

echo Abriendo navegador...
start http://localhost:8080/App_Proveedor_JPA/

echo.
echo COMANDOS UTILES:
echo   Detener Tomcat: %INSTALL_DIR%\bin\shutdown.bat
echo   Iniciar Tomcat: %INSTALL_DIR%\bin\startup.bat
echo   Ver logs: %INSTALL_DIR%\logs\catalina.out
echo.
echo Presiona cualquier tecla para cerrar esta ventana...
pause >nul
