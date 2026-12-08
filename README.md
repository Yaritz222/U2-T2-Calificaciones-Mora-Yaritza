# 🎓 API RESTful — Sistema de Gestión de Calificaciones (`Calificaciones`)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![H2 Database](https://img.shields.io/badge/H2_Database-In--Memory-09476B?style=for-the-badge&logo=databricks&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-Collection_Included-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

> Servicio web RESTful desarrollado en **Java 21** y **Spring Boot**, estructurado bajo una **arquitectura limpia de 7 capas (MVC)** con persistencia en **Spring Data JPA (H2)**, generación automática de códigos únicos (`CAL-XXXX`), reglas de negocio de evaluación académica, validaciones con Jakarta Validation y manejo global centralizado de excepciones.

---

## 📋 Datos Académicos

| Campo | Detalle |
| :--- | :--- |
| **Estudiante** | Yaritza Cristhel Mora Quijije |
| **Unidad / Tarea** | Unidad 2 — Tarea 2 (`U2-T2`) |
| **Recurso Principal** | `/api/calificaciones` |
| **Colección Postman** | `API_Calificaciones_SpringBoot.postman_collection.json` |

---

## 🏗️ Arquitectura del Proyecto (7 Capas)

El proyecto separa responsabilidades en 7 paquetes bien definidos dentro de `src/main/java/ec/edu/uteq/calificaciones`:

```text
src/main/java/ec/edu/uteq/calificaciones
├── 📦 component/      # Inicialización automática de datos (DataLoader) y generador de códigos (GeneradorCodigo)
├── 📦 controller/     # Controlador REST (CalificacionController) con rutas y códigos de estado HTTP
├── 📦 dto/            # Objetos de transferencia de datos (RequestDTO, PatchRequestDTO, ResponseDTO)
├── 📦 error/          # Excepciones personalizadas y controlador global (@RestControllerAdvice)
├── 📦 model/          # Entidad JPA (Calificacion) y reglas de dominio (cálculo de promedio y observación)
├── 📦 repository/     # Interfaz JpaRepository con consultas derivadas personalizadas
└── 📦 service/        # Lógica de negocio, validaciones de integridad y mapeo DTO <-> Entidad

⚙️ Reglas de Negocio ImplementadasIdentificador de negocio automático: Al registrar una calificación, el sistema genera automáticamente un código único secuencial con formato CAL-0001, CAL-0002, etc.Validación de notas: Tanto notaParcial como notaFinal deben encontrarse estrictamente en el rango de 0.0 a 10.0.Cálculo automático de observación: Según el promedio entre la nota parcial y final, la entidad determina automáticamente si el estudiante está Aprobado ($\ge 7.0$), Supletorio ($\ge 5.0$ y $< 7.0$) o Reprobado ($< 5.0$).Control de unicidad: No se permite registrar dos calificaciones con el mismo codigoActa (retorna 409 Conflict).Protección de registros inactivos: No se permite modificar mediante PUT una calificación cuyo estado sea inactivo (estado = false), retornando 400 Bad Request.🚀 Instalación y EjecuciónClonar el repositorio:Bashgit clone [https://github.com/TU-USUARIO/U2-T2-Calificaciones-Mora-Yaritza.git](https://github.com/TU-USUARIO/U2-T2-Calificaciones-Mora-Yaritza.git)
cd U2-T2-Calificaciones-Mora-Yaritza
Ejecutar la aplicación con Maven:Bash./mvnw spring-boot:run
(O ejecutar directamente la clase principal desde IntelliJ IDEA).Carga inicial automática: Al arrancar, el componente DataLoader inserta 10 registros ficticios en la tabla CALIFICACIONES listos para consultar y probar.🗄️ Base de Datos en Memoria (H2 Console)URL de acceso: http://localhost:8080/h2-consoleJDBC URL: jdbc:h2:mem:calificacionesdbUsuario: saContraseña: (dejar en blanco)📸 Evidencia — Base de Datos H2 con los 10 Registros Iniciales(Pega aquí tu captura de H2 Console mostrando la consulta SELECT * FROM CALIFICACIONES)🔌 Documentación de Endpoints (/api/calificaciones)#MétodoEndpointDescripciónCódigo HTTP1GET/api/calificacionesObtiene el listado completo de calificaciones200 OK2GET/api/calificaciones/{id}Consulta una calificación específica por su ID200 OK3GET/api/calificaciones/activosLista únicamente las calificaciones activas (estado = true)200 OK4GET/api/calificaciones/totalRetorna el conteo total de registros en base de datos200 OK5GET/api/calificaciones/buscar?valor={texto}Busca calificaciones por nombre del estudiante200 OK6GET/api/calificaciones/filtrar?criterio={texto}Filtra calificaciones por asignatura200 OK7POST/api/calificacionesRegistra una nueva calificación (CAL-XXXX)201 Created8PUT/api/calificaciones/{id}Actualiza completamente un registro existente200 OK9PATCH/api/calificaciones/{id}Actualiza parcialmente uno o varios campos200 OK10DELETE/api/calificaciones/{id}Elimina una calificación por su ID204 No ContentEjemplo de Cuerpo JSON (POST /api/calificaciones)JSON{
  "codigoActa": "ACTA-2026-011",
  "estudianteNombre": "Sofia Valentina Mora",
  "asignatura": "Arquitectura de Software",
  "periodoAcademico": "2026-1",
  "notaParcial": 9.0,
  "notaFinal": 9.3
}
🧪 Pruebas de API con PostmanEn la raíz del repositorio se incluye la colección exportada API_Calificaciones_SpringBoot.postman_collection.json con 14 escenarios de prueba listos para importar.📸 Evidencia 1 — Colección Completa en Postman (14 Peticiones)(Pega aquí tu captura donde se ve el panel izquierdo de Postman con las 14 peticiones organizadas)📸 Evidencia 2 — Creación de Registro (POST — 201 Created)(Pega aquí tu captura de Postman creando CAL-0011 con respuesta 201 Created)📸 Evidencia 3 — Actualización Parcial (PATCH — 200 OK)(Pega aquí tu captura de Postman ejecutando PATCH con respuesta 200 OK)📸 Evidencia 4 — Manejo de Errores (409 Conflict y 400 Bad Request)(Pega aquí tus capturas de validación de código duplicado 409 y nota fuera de rango 400)🛡️ Respuesta Estandarizada de ErroresTodas las excepciones son capturadas por GlobalExceptionHandler devolviendo una estructura JSON uniforme:JSON{
  "timestamp": "2026-12-08T12:00:57.389554500",
  "status": 409,
  "error": "Conflict",
  "message": "Ya existe una calificacion registrada con el codigo de acta: ACTA-2026-001",
  "path": "/api/calificaciones"
}

---