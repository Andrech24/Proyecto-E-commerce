# CRM-APP – Modelo de Entidades (POO)

## Requisitos
- Java 17
- VS Code (con Extension Pack for Java) o IntelliJ

## Cómo ejecutar en VS Code
1. Abrir carpeta: `crm-app/`
2. Terminal:
   - Windows: `.\mvnw.cmd clean compile`
   - Linux/Mac: `./mvnw clean compile`
3. Ejecutar **ModelSmokeTest**:
   - Abrir `src/main/java/com/dasudla/crm_app/model/ModelSmokeTest.java`
   - Clic derecho → **Run Java**
   - (Opcional) por consola: `mvn -q -DskipTests exec:java`

## Nota
Este proyecto **solo** implementa el **modelo POO**. No hay base de datos ni API aún.
