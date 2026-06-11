# Bitácora de Desarrollo Asistido - Proyecto Tareas

## Prompts Utilizados
1. Tengo errores de resolución en pom.xml con Spring Boot 4.0.6. Solicito la configuración optimizada del archivo y los comandos para limpiar caché y forzar el re-indexado.
2. El error Unresolved plugin persiste tras mvnw clean install. ¿Cómo puedo verificar la integridad del repositorio local .m2 para descartar conflictos de versiones?
3. Tengo una advertencia por @MockBean en Spring Boot 4.0.6. ¿Cuál es la alternativa recomendada para inyección de mocks en tests integrales con JUnit 5?
4. Iniciando el diseño de persistencia para un CRUD de tareas. Solicito el esquema de la entidad Tarea bajo estándares JPA con las configuraciones básicas de Spring Boot.
5. Solicito la implementación de los endpoints REST (GET, POST, PUT, DELETE) en el TareaController, integrándolos correctamente con TareaRepository.
6. Al ejecutar un POST obtengo un JSON parse error. ¿Cómo debo ajustar el RequestBody para asegurar la correcta deserialización del objeto Tarea?
7. Para mejorar la robustez de la API, necesito implementar un manejo de excepciones global. ¿Cómo puedo utilizar @ControllerAdvice y @ExceptionHandler para capturar errores de tipo ResourceNotFoundException y retornar respuestas HTTP 404 estandarizadas en lugar de errores 500?
8. Para asegurar la integridad de la API, requiero implementar validaciones en el modelo Tarea. ¿Cómo configuro las anotaciones @NotBlank y @Size en la entidad para garantizar que el titulo cumpla con los requisitos mínimos de negocio antes de ser procesado por el controlador, integrándolo con @Valid?
9. Solicito el refactor del método update en el controlador para persistir los nuevos campos (descripcion, estado) de forma atómica mediante el repositorio.
10. Realiza una auditoría técnica del sistema bajo Spring Boot 4.0.6. Evalúa el cumplimiento de principios SOLID, la modularidad y la eficiencia de la capa de persistencia.


## Ejemplos de Código Corregido
* **Ejemplo 1:** La primera sugerencia de configuración de dependencias presentó conflictos de compatibilidad con el ecosistema de Spring Boot 4.0.6. Corrección: Se realizó una limpieza profunda del repositorio local .m2 y se ajustó el archivo pom.xml para asegurar la correcta resolución de los plugins de compilación, alineándolos con la versión estable del framework.
* **Ejemplo 2:** La sugerencia inicial utilizaba MockBean, cuya implementación en versiones previas está siendo deprecada. Corrección: Se sustituyó por el patrón de inyección de dependencias recomendado en Spring Boot 4.0.6, asegurando la compatibilidad con JUnit 5 y eliminando las advertencias de deprecación.

## Revisión Crítica Final
La arquitectura implementada bajo Spring Boot 4.0.6 asegura una adecuada organización de componentes, logrando una estructura modular y eficiente para la persistencia de datos mediante JPA. El código es mantenible y sigue los estándares actuales para el desarrollo de APIs RESTful.