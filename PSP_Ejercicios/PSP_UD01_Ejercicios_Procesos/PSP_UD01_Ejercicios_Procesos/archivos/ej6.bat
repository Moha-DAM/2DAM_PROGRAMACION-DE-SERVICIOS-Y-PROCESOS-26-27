@echo off
REM ===== ej6.bat: archivo preparado para el Ejer6 =====
echo Hola, soy el archivo ej6.bat
echo Hoy es %date% y son las %time%
echo.
echo Archivos de la carpeta actual:
dir /b
echo.
echo Ahora lanzo un comando que NO existe. Su error ira al archivo de errores.
comando_que_no_existe
echo Fin de ej6.bat
REM exit /b 0 = el .bat termina bien (codigo 0), como System.exit(0) en Java
exit /b 0
