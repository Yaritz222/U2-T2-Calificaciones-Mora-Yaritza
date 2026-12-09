# 🎓 API RESTful — Sistema de Gestión de Calificaciones (`Calificaciones`)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.3-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![H2 Database](https://img.shields.io/badge/H2_Database-In--Memory-09476B?style=for-the-badge&logo=databricks&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-Collection_Included-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

> Servicio web RESTful desarrollado en **Java 21** y **Spring Boot**, estructurado bajo una **arquitectura limpia de 7 capas (MVC)** con persistencia en **Spring Data JPA (H2)**, generación automática de códigos únicos (`CAL-XXXX`), reglas de negocio de evaluación académica, validaciones con Jakarta Validation y manejo global centralizado de excepciones.

---

## 📋 Datos Académicos

| Campo | Detalle |
| :--- | :--- |
| **Estudiante** | Yaritza Cristhel Mora Quijije |
| **Institución** | Universidad Técnica Estatal de Quevedo (UTEQ) |
| **Unidad / Tarea** | Unidad 2 – Tarea 2 (`U2-T2`) |
| **Recurso Principal** | `/api/calificaciones` |
| **Colección Postman** | `API_Calificaciones_SpringBoot.postman_collection.json` |

---

## 🏗️ Arquitectura del Proyecto

El código fuente sigue una estructura modular organizada en 7 paquetes principales dentro de `ec.edu.uteq.calificaciones`:

```text
src/main/java/ec/edu/uteq/calificaciones/
├── component/    # Precarga de datos iniciales (DataLoader) y generación de códigos (GeneradorCodigo)
├── controller/   # Controlador REST (/api/calificaciones) con soporte para GET, POST, PUT, PATCH y DELETE
├── dto/          # Objetos de transferencia de datos (Request, PatchRequest, Response)
├── error/        # Excepciones personalizadas y manejador global (GlobalExceptionHandler)
├── model/        # Entidad JPA Calificacion mapeada a la tabla calificaciones
├── repository/   # Interfaz JpaRepository con consultas derivadas y personalizadas
└── service/      # Lógica transaccional, cálculos automáticos y validaciones de negocio

⚙️ Instalación y Ejecución
Clonar el repositorio:

Bash
git clone [https://github.com/YaritzaMora/U2-T2-Calificaciones-Mora-Yaritza.git](https://github.com/YaritzaMora/U2-T2-Calificaciones-Mora-Yaritza.git)
cd U2-T2-Calificaciones-Mora-Yaritza
Ejecutar la aplicación con Maven:

Bash
./mvnw spring-boot:run
Accesos locales:

API Base URL: http://localhost:8080/api/calificaciones

Consola Web H2: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:calificacionesdb

User Name: sa

Password: (dejar en blanco)

Nota: Al arrancar el servidor, DataLoader precarga automáticamente 10 registros académicos de prueba en la base de datos en memoria.

🔌 Endpoints DisponiblesMétodoEndpointDescripciónCódigo ÉxitoGET/api/calificacionesLista todas las calificaciones registradas200 OKGET/api/calificaciones/{id}Obtiene el detalle de una calificación por su ID200 OKGET/api/calificaciones/activosLista únicamente los registros con estado = true200 OKGET/api/calificaciones/totalDevuelve el conteo total de registros almacenados200 OKGET/api/calificaciones/buscar?valor=...Busca registros por coincidencia en nombre de estudiante200 OKGET/api/calificaciones/filtrar?criterio=...Filtra registros por asignatura200 OKPOST/api/calificacionesCrea una nueva calificación y genera su código CAL-XXXX201 CreatedPUT/api/calificaciones/{id}Actualiza completamente un registro existente200 OKPATCH/api/calificaciones/{id}Actualiza parcialmente uno o varios atributos200 OKDELETE/api/calificaciones/{id}Elimina un registro por su ID204 No Content

📸 Evidencias de Funcionamiento
1. Ejecución de la Aplicación y Creación de Esquema H2
<img width="886" height="455" alt="image" src="https://github.com/user-attachments/assets/0065ef0c-81a7-4c0c-8956-cc35b693382f" />

2. Persistencia de Registros Iniciales en H2 Console
<img width="886" height="408" alt="image" src="https://github.com/user-attachments/assets/7836ab56-4bd2-4198-97f1-b576b093954a" />

3. Consulta General de Calificaciones (GET /api/calificaciones)
<img width="852" height="374" alt="image" src="https://github.com/user-attachments/assets/33e16df0-74bd-4b1d-a205-2a7452b543e5" />

4. Creación de Registro (POST /api/calificaciones)
<img width="721" height="395" alt="image" src="https://github.com/user-attachments/assets/104d4413-2292-46d2-ae1f-c59c1ffd9dc3" />

5. Manejo de Errores y Validaciones (400 Bad Request)
<img width="788" height="421" alt="image" src="https://github.com/user-attachments/assets/dbb1ffdd-d783-49ef-b1cd-b573a1783b05" />
