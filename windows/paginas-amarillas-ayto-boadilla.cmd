@echo off
rem Lanzador Windows para 📒 Páginas Amarillas — Ayuntamiento de Boadilla del Monte (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0paginas-amarillas-ayto-boadilla.ps1" %*
exit /b %ERRORLEVEL%
