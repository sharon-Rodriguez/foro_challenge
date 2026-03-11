# 💬 Foro Hub

API REST desarrollada con **Java + Spring Boot** que permite gestionar tópicos de un foro, con autenticación y seguridad mediante **JWT tokens**.

---

## ✨ Funcionalidades

- 🔐 **Registro de usuarios** — Crea tu cuenta con contraseña encriptada
- 🔑 **Login con JWT** — Autenticación segura con tokens
- 📝 **Crear tópico** — Registra nuevos tópicos en el foro
- 📋 **Listar tópicos** — Muestra todos los tópicos con paginación
- 🔍 **Detalle de tópico** — Consulta un tópico por ID
- ✏️ **Actualizar tópico** — Modifica un tópico existente
- 🗑️ **Eliminar tópico** — Borra un tópico por ID
- ❌ **Sin duplicados** — No permite registrar el mismo tópico más de una vez

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Versión |
|---|---|
| Java | 17+ |
| Spring Boot | 4.x |
| Spring Security | 4.x |
| Spring Data JPA | 4.x |
| PostgreSQL | 17 |
| JWT (Auth0) | 4.2.1 |
| Lombok | - |
| Hibernate | 7.x |

---

## ⚙️ Requisitos previos

- Java 17 o superior
- PostgreSQL instalado y corriendo
- Maven
- Postman o Insomnia para probar la API

---

## 🚀 Instalación y configuración

1. **Clona el repositorio**
```bash
git clone https://github.com/TU_USUARIO/foro-challenge.git
cd foro-challenge
```

2. **Crea la base de datos en PostgreSQL**
```sql
CREATE DATABASE foro;
```

3. **Configura las credenciales** en `src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/foro
spring.datasource.username=postgres

spring.jpa.hibernate.ddl-auto=update
api.security.secret=tu_secret_jwt
```

4. **Ejecuta el proyecto** desde IntelliJ con ▶️ o con:
```bash
mvn spring-boot:run
```

---

## 📋 Endpoints

### Autenticación
| Método | URL | Descripción | Auth |
|---|---|---|---|
| POST | `/login/registro` | Registrar usuario | No |
| POST | `/login` | Iniciar sesión y obtener token | No |

### Tópicos
| Método | URL | Descripción | Auth |
|---|---|---|---|
| POST | `/topicos` | Crear tópico | ✅ Token |
| GET | `/topicos` | Listar todos los tópicos | ✅ Token |
| GET | `/topicos/{id}` | Detalle de un tópico | ✅ Token |
| PUT | `/topicos/{id}` | Actualizar tópico | ✅ Token |
| DELETE | `/topicos/{id}` | Eliminar tópico | ✅ Token |

---

## 🔐 Cómo usar la autenticación

1. Registra un usuario en `POST /login/registro`:
```json
{
  "login": "usuario@email.com",
  "clave": "123456"
}
```

2. Inicia sesión en `POST /login` y copia el token que devuelve.

3. En cada petición agrega el header:
```
Authorization: Bearer TU_TOKEN
```

---

## 📦 Ejemplo de creación de tópico

`POST /topicos`
```json
{
  "titulo": "Mi primer tópico",
  "mensaje": "Este es mi mensaje",
  "autor": "admin",
  "nombreCurso": "Java"
}
```

---

## 🗂️ Estructura del proyecto

```
src/main/java/com/aluracursos/
├── ForoChallengeApplication.java
├── controller/
│   ├── AutenticacionController.java
│   └── TopicoController.java
├── domain/
│   ├── topico/
│   │   ├── Topico.java
│   │   ├── TopicoRepository.java
│   │   ├── DatosRegistroTopico.java
│   │   ├── DatosActualizarTopico.java
│   │   └── DatosRespuestaTopico.java
│   └── usuario/
│       ├── Usuario.java
│       ├── UsuarioRepository.java
│       └── DatosAutenticacionUsuario.java
└── infra/
    └── security/
        ├── SecurityConfigurations.java
        ├── SecurityFilter.java
        └── TokenService.java
```

---

## 👩‍💻 Desarrollado por

**Sharon Rodriguez** — Challenge Alura LATAM + Oracle Next Education
