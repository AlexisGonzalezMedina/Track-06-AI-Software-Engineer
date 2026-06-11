# Proyecto Aplicación CRUD Construida con Desarrollo Asistido por IA

Desarrollo de una API REST de gestión de tareas (to-do) construida íntegramente con
asistencia de inteligencia artificial, utilizando la capa gratuita de Gemini como par de programación para escribir el código. Este proyecto se centra en la creación de una aplicación CRUD (Crear, Leer, Actualizar, Eliminar) para gestionar tareas, demostrando cómo la IA puede ser una herramienta valiosa en el proceso de desarrollo de software.

## Tecnologías Utilizadas
* **Framework:** Spring Boot 4.0.6
* **Lenguaje:** Java 26
* **IDE:** IntelliJ IDEA
* **Build Tool:** Maven


## Contenido Requerido
* **API REST de tareas**
* **Endpoints CRUD:**
  - `POST /api/tareas`: Crear una nueva tarea.
  - `GET  /api/tareas`: Obtener todas las tareas.
  - `GET /api/tareas/{id`: Obtener una tarea por su ID.
  - `PUT  /api/tareas/{id}`: Actualizar una tarea existente.
  - `DELETE /api/tareas/{id}`: Eliminar una tarea por su ID.


## Instalación y Ejecución
1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/AlexisGonzalezMedina/Track-06-AI-Software-Engineer.git
   cd nombre-del-proyecto

2. **Ejecución en Windows (PowerShell):**
   ```bash
   .\mvnw.cmd spring-boot:run

3. **Validación de la API:**
   Una vez que el servidor esté activo, puedes interactuar con los endpoints mediante Postman en:
   ```bash
   URL Base: http://localhost:8081/api/tareas
   

## Plataforma de IA elegida y justificación

Para el desarrollo técnico de este proyecto, se utilizó Google Gemini (versión gratuita) como herramienta de asistencia, elegida frente a otras opciones (como Cursor o Windsurf) por las siguientes razones:

1. **Razonamiento técnico profundo:** Gemini destacó por su capacidad para explicar el porqué de cada configuración de Spring Boot 4.0.6, permitiendo un aprendizaje significativo en lugar de solo autocompletar código.
2. **Diagnóstico de errores:** Su habilidad para analizar logs de error complejos (como conflictos de puertos) permitió una resolución de problemas ágil y precisa.
3. **Calidad de arquitectura:** La herramienta facilitó la aplicación de estándares de ingeniería (como la separación de capas y la inyección de dependencias) para asegurar que la API fuera escalable y mantenible.

