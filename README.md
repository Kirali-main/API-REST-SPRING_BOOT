# 🎓 API REST - Gestión Académica (Spring Boot)

API RESTful desarrollada con **Java y Spring Boot** para la administración y consulta de **Docentes y Estudiantes**. Implementa una arquitectura limpia en capas, manejo centralizado de excepciones y documentación interactiva mediante Swagger/OpenAPI.

---

### 🛠️ Tecnologías y Herramientas
* **Lenguaje:** Java
* **Framework:** Spring Boot
* **Gestor de dependencias:** Gradle
* **Documentación API:** Swagger / OpenAPI (`SwaggerConfig`)
* **Arquitectura:** Controladores, Servicios, Repositorios y Modelos DTO/Entidades

---

### 📂 Estructura del Proyecto

```text
src/main/java/com/example/demo/
├── config/          # Configuración de Swagger / OpenAPI
├── controllers/     # Endpoints REST (DocenteController, EstudianteController)
├── exceptions/      # Manejo global de errores (GlobalExceptionHandler, ErrorResponse)
├── models/          # Entidades y modelos de respuesta estandarizados (ResponseModel)
├── repositories/    # Capa de acceso a datos
└── services/        # Lógica de negocio (DocenteService, EstudianteService)
