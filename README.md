# Pac-Man Mini API

## Descripción general

<!-- Pendiente: describir el proyecto. -->

## Funcionalidad

<!-- Pendiente: describir qué hace la API. -->

## Levantar la API

### Requisitos

- JDK 21 instalado y disponible en la variable de entorno `JAVA_HOME`.
- Conexión a Internet para descargar Maven y las dependencias la primera vez.

### Pasos en Windows

1. Abre PowerShell en la carpeta que contiene `pacman-api` y entra al proyecto:

   ```powershell
   cd .\pacman-api
   ```

2. Comprueba la versión de Java:

   ```powershell
   java -version
   ```

3. Inicia la aplicación con el Maven Wrapper incluido:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

4. En otra terminal de PowerShell, comprueba que la API responde:

   ```powershell
   Invoke-RestMethod http://localhost:8080/api/pacman/status
   ```

Para detener la aplicación, presiona `Ctrl+C` en la terminal donde está ejecutándose.

## Pipeline

<!-- Pendiente: documentar el pipeline que se ejecutará. -->

## Arquitectura del pipeline y agente

<!-- Pendiente: documentar la arquitectura del pipeline y su agente. -->

## Validaciones

<!-- Pendiente: documentar las validaciones del pipeline. -->
