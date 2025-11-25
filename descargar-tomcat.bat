@echo off
echo ============================================
echo   DESCARGA MANUAL DE APACHE TOMCAT
echo ============================================
echo.
echo Por favor, sigue estos pasos:
echo.
echo 1. Abre tu navegador en esta URL:
echo    https://tomcat.apache.org/download-10.cgi
echo.
echo 2. Descarga: "64-bit Windows zip" (apache-tomcat-10.1.xx-windows-x64.zip)
echo.
echo 3. Extrae el archivo ZIP en esta carpeta:
echo    %~dp0
echo.
echo 4. Renombra la carpeta extraida a "tomcat"
echo.
echo 5. Ejecuta: iniciar-aplicacion.bat
echo.
echo ============================================
echo.
echo Abriendo pagina de descarga...
start https://tomcat.apache.org/download-10.cgi
echo.
pause
