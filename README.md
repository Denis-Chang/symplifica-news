# symplifica-news

Backend de la prueba técnica Symplifica: job horario (JobRunr) que consume el RSS de Portafolio, resume titulares con **Ollama** vía **LangChain4j** (starter Spring Boot 4, sin llamadas HTTP directas al API de Ollama) y envía un correo HTML (Spring Mail + Thymeleaf).

## Requisitos previos

| Componente | Uso en el proyecto |
|------------|-------------------|
| **Java 25** | Compilación y ejecución (`pom.xml` fija `java.version` 25). |
| **Maven 3.9+** | Build y tests (`mvn`, no hace falta wrapper obligatorio). |
| **PostgreSQL 18** | Base de datos, Flyway y almacenamiento de JobRunr. |
| **Ollama** | Modelo local para el resumen de titulares (vía LangChain4j). |
| **SMTP** (opcional en dev) | Envío del digest; en local suele usarse **MailHog** u otro relay sin TLS. |

---

## Instalación y configuración de requisitos

### Java 25 y Maven (Windows)

1. **JDK 25** (ejemplo con winget):

   ```powershell
   winget install --id Microsoft.OpenJDK.25 -e --source winget --accept-package-agreements --accept-source-agreements
   ```

2. Comprueba instalación y **cierra y abre la terminal** si el `PATH` no se actualiza:

   ```powershell
   java -version
   ```

3. **Maven**: descarga el binario desde [Apache Maven](https://maven.apache.org/download.cgi), descomprime (por ejemplo en `%LOCALAPPDATA%\Maven`) y añade la carpeta `bin` al **PATH** del usuario. Verifica:

   ```powershell
   mvn -version
   ```

### PostgreSQL 18

1. Instala PostgreSQL 18 y deja el servicio en ejecución (puerto por defecto **5432**).

2. Crea **usuario**, **contraseña** y **base de datos**. El proyecto asume por defecto los tres con el mismo nombre `symplifica` (base de datos / usuario / contraseña). Con `psql` como superusuario (`postgres`):

   ```sql
   CREATE USER symplifica WITH PASSWORD 'symplifica';
   CREATE DATABASE symplifica OWNER symplifica;
   GRANT ALL PRIVILEGES ON DATABASE symplifica TO symplifica;
   ```

   Si usas otros nombres, define `DATABASE_URL`, `DATABASE_USER` y `DATABASE_PASSWORD` (ver tabla más abajo).

3. La aplicación usa **Flyway** al arrancar: no hace falta crear tablas a mano si las migraciones pueden conectarse.

### Ollama

1. Instala [Ollama](https://ollama.com/download) y arranca el servicio (suele quedar en `http://localhost:11434`).

2. Descarga un modelo compatible con tu hardware, por ejemplo:

   ```bash
   ollama pull llama3.2
   ```

3. El nombre del modelo debe coincidir con `OLLAMA_MODEL` (por defecto `llama3.2` en `application.yml`). Si usas otro modelo, exporta la variable o edita la propiedad `langchain4j.ollama.chat-model.model-name`.

### Correo (SMTP) en desarrollo

Por defecto la app apunta a `MAIL_HOST=localhost` y `MAIL_PORT=1025` (típico de **MailHog**). Opciones:

- **MailHog**: ejecuta el binario o imagen Docker y abre la UI (suele ser `http://localhost:8025`) para ver los correos capturados.
- **SMTP real** (Gmail, proveedor, etc.): configura `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`, y si aplica `MAIL_SMTP_AUTH=true` y `MAIL_STARTTLS=true` según tu proveedor.

Los destinatarios del digest se configuran con `NEWS_MAIL_TO` o la lista `news.mail.recipients` en `application.yml`.

---

## Variables de entorno (resumen)

Puedes exportar variables en la terminal o usar un `.env` con herramientas externas; Spring las resuelve como abajo.

| Variable | Descripción | Valor por defecto (si no defines nada) |
|----------|-------------|----------------------------------------|
| `DATABASE_URL` | JDBC PostgreSQL | `jdbc:postgresql://localhost:5432/symplifica` |
| `DATABASE_USER` | Usuario PostgreSQL | `symplifica` |
| `DATABASE_PASSWORD` | Contraseña PostgreSQL | `symplifica` |
| `OLLAMA_BASE_URL` | API de Ollama | `http://localhost:11434` |
| `OLLAMA_MODEL` | Nombre del modelo Ollama | `llama3.2` |
| `NEWS_MAIL_TO` | Destinatario del digest (una dirección) | `destinatario@example.com` |
| `NEWS_MAIL_FROM` | Remitente `From` del correo | `digest@symplifica.local` |
| `MAIL_HOST` / `MAIL_PORT` | Servidor SMTP | `localhost` / `1025` |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | Credenciales SMTP si tu servidor las exige | vacío |
| `MAIL_SMTP_AUTH` / `MAIL_STARTTLS` | Auth y TLS SMTP | `false` |
| `JOBRUNR_DASHBOARD_PORT` | Panel JobRunr | `8000` |
| `SERVER_PORT` | Puerto HTTP de la API | `8080` |

Panel **JobRunr**: `http://localhost:8000` (ajusta el puerto con `JOBRUNR_DASHBOARD_PORT`).

---

## Ejecución local (orden recomendado)

1. **PostgreSQL** en marcha y base `symplifica` (o equivalente con variables).
2. **Ollama** en marcha y modelo descargado (`ollama list` para comprobar).
3. **SMTP de prueba** (MailHog en 1025) si quieres ver el correo sin enviar a Internet.
4. Desde la raíz del repositorio:

   ```bash
   mvn clean test
   mvn spring-boot:run
   ```

5. API: `http://localhost:8080`. El job recurrente y el digest dependen de RSS, Ollama y correo; la primera ejecución puede tardar según red y modelo.

---

## Pruebas unitarias

No usan red, base de datos ni Ollama real (cliente RSS y `ChatModel` / `JavaMailSender` mockeados donde aplica).

```bash
mvn test
```

---

## Endpoints REST (bonus)

- `GET /api/users` — listado de usuarios (sin contraseña).
- `GET /api/news-job-logs` — últimas 50 ejecuciones del job de noticias.

---

## Documento PDF de entrega

El archivo de una página está en [docs/proyecto-symplifica-news.pdf](docs/proyecto-symplifica-news.pdf). Para regenerarlo (texto compatible con Helvetica / Latin-1 en el generador):

```bash
python docs/generate_pdf.py
```

---

## Licencia

Código de muestra para la prueba técnica; uso acotado a evaluación salvo acuerdo en contrario.
