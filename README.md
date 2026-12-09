<div align="center">

# 🌸 API RESTful — Sistema de Gestión de Calificaciones 🌸
### 🎀 *Java 21 • Spring Boot 4.1.3 • Spring Data JPA • H2 Database* 🎀

<p>
  <img src="https://img.shields.io/badge/Java-21-F8BBD0?style=for-the-badge&logo=openjdk&logoColor=6D214F" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Spring_Boot-4.1.3-FADADD?style=for-the-badge&logo=spring-boot&logoColor=6D214F" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/H2_Database-In--Memory-F48FB1?style=for-the-badge&logo=databricks&logoColor=white" alt="H2 Database"/>
  <img src="https://img.shields.io/badge/Postman-Collection_Included-FCE4EC?style=for-the-badge&logo=postman&logoColor=6D214F" alt="Postman"/>
</p>

> 🌷 *Servicio web RESTful desarrollado en **Java 21** y **Spring Boot**, estructurado bajo una **arquitectura limpia de 7 capas (MVC)** con persistencia en **Spring Data JPA (H2)**, generación automática de códigos únicos (`CAL-XXXX`), reglas de negocio de evaluación académica, validaciones con Jakarta Validation y manejo global centralizado de excepciones.*

</div>

---

## 🎀 Datos Académicos

<div align="center">

| 🌷 Campo | 💗 Detalle |
| :--- | :--- |
| **👩‍💻 Estudiante** | Yaritza Cristhel Mora Quijije |
| **🏛️ Institución** | Universidad Técnica Estatal de Quevedo (UTEQ) |
| **📚 Unidad / Tarea** | Unidad 2 – Tarea 2 (`U2-T2`) |
| **🔗 Recurso Principal** | `/api/calificaciones` |
| **🧪 Colección Postman** | `API_Calificaciones_SpringBoot.postman_collection.json` |

</div>

---

## 🌸 Arquitectura del Proyecto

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
```

---

## ✨ Instalación y Ejecución

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/YaritzaMora/U2-T2-Calificaciones-Mora-Yaritza.git](https://github.com/YaritzaMora/U2-T2-Calificaciones-Mora-Yaritza.git)
   cd U2-T2-Calificaciones-Mora-Yaritza
   ```

2. **Ejecutar la aplicación con Maven:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Accesos locales:**
   * **API Base URL:** `http://localhost:8080/api/calificaciones`
   * **Consola Web H2:** `http://localhost:8080/h2-console`
     * **JDBC URL:** `jdbc:h2:mem:calificacionesdb`
     * **User Name:** `sa`
     * **Password:** *(dejar en blanco)*

> 🌷 **Nota:** Al arrancar el servidor, `DataLoader` precarga automáticamente 10 registros académicos de prueba en la base de datos en memoria.

---

## 💌 Endpoints Disponibles

| 🏷️ Método | 🔗 Endpoint | 📝 Descripción | ✨ Código Éxito |
| :--- | :--- | :--- | :--- |
| ![GET](https://img.shields.io/badge/GET-FCE4EC?style=flat-square&logoColor=6D214F) | `/api/calificaciones` | Lista todas las calificaciones registradas | `200 OK` |
| ![GET](https://img.shields.io/badge/GET-FCE4EC?style=flat-square&logoColor=6D214F) | `/api/calificaciones/{id}` | Obtiene el detalle de una calificación por su ID | `200 OK` |
| ![GET](https://img.shields.io/badge/GET-FCE4EC?style=flat-square&logoColor=6D214F) | `/api/calificaciones/activos` | Lista únicamente los registros con `estado = true` | `200 OK` |
| ![GET](https://img.shields.io/badge/GET-FCE4EC?style=flat-square&logoColor=6D214F) | `/api/calificaciones/total` | Devuelve el conteo total de registros almacenados | `200 OK` |
| ![GET](https://img.shields.io/badge/GET-FCE4EC?style=flat-square&logoColor=6D214F) | `/api/calificaciones/buscar?valor=...` | Busca registros por coincidencia en nombre de estudiante | `200 OK` |
| ![GET](https://img.shields.io/badge/GET-FCE4EC?style=flat-square&logoColor=6D214F) | `/api/calificaciones/filtrar?criterio=...` | Filtra registros por asignatura | `200 OK` |
| ![POST](https://img.shields.io/badge/POST-F8BBD0?style=flat-square&logoColor=6D214F) | `/api/calificaciones` | Crea una nueva calificación y genera su código `CAL-XXXX` | `201 Created` |
| ![PUT](https://img.shields.io/badge/PUT-F48FB1?style=flat-square&logoColor=white) | `/api/calificaciones/{id}` | Actualiza completamente un registro existente | `200 OK` |
| ![PATCH](https://img.shields.io/badge/PATCH-FADADD?style=flat-square&logoColor=6D214F) | `/api/calificaciones/{id}` | Actualiza parcialmente uno o varios atributos | `200 OK` |
| ![DELETE](https://img.shields.io/badge/DELETE-EC407A?style=flat-square&logoColor=white) | `/api/calificaciones/{id}` | Elimina un registro por su ID | `204 No Content` |

---

## 📸 Evidencias de Funcionamiento

### 🌷 1. Ejecución de la Aplicación y Creación de Esquema H2
<div align="center">
  <img width="886" height="455" alt="Ejecución Spring Boot" src="https://github.com/user-attachments/assets/0065ef0c-81a7-4c0c-8956-cc35b693382f" />
</div>

### 🌷 2. Persistencia de Registros Iniciales en H2 Console
<div align="center">
  <img width="886" height="408" alt="Registros H2 Console" src="https://github.com/user-attachments/assets/7836ab56-4bd2-4198-97f1-b576b093954a" />
</div>

### 🌷 3. Consulta General de Calificaciones (`GET /api/calificaciones`)
<div align="center">
  <img width="852" height="374" alt="GET Calificaciones" src="https://github.com/user-attachments/assets/33e16df0-74bd-4b1d-a205-2a7452b543e5" />
</div>

### 🌷 4. Creación de Registro (`POST /api/calificaciones`)
<div align="center">
  <img width="721" height="395" alt="POST Calificaciones" src="https://github.com/user-attachments/assets/104d4413-2292-46d2-ae1f-c59c1ffd9dc3" />
</div>

### 🌷 5. Manejo de Errores y Validaciones (`400 Bad Request`)
<div align="center">
  <img width="788" height="421" alt="Error 400 Bad Request" src="https://github.com/user-attachments/assets/dbb1ffdd-d783-49ef-b1cd-b573a1783b05" />
</div>

---

<div align="center">
  <p>🌸 <strong>Desarrollado por Yaritza Cristhel Mora Quijije</strong> • Universidad Técnica Estatal de Quevedo (UTEQ) • 2026 🌸</p>
</div>
