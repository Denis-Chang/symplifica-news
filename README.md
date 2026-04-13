# symplifica-news

Backend de la prueba técnica Symplifica: job horario (JobRunr) que consume el RSS de Portafolio, resume titulares con **Ollama** vía **LangChain4j** (starter Spring Boot 4, sin llamadas HTTP directas al API de Ollama) y envía un correo HTML (Spring Mail + Thymeleaf).

## Requisitos previos

- **Java 25** y **Maven** (última estable).
- **PostgreSQL 18** con una base de datos y usuario (por defecto se asume `symplifica` / `symplifica` / `symplifica`).
- **Ollama** instalado y en ejecución, con un modelo descargado (por ejemplo `ollama pull llama3.2`). El nombre del modelo se configura con `OLLAMA_MODEL`.
- Servidor **SMTP** accesible (o herramienta local como **MailHog** / **GreenMail**) si quieres ver correos reales.

## Variables de entorno y propiedades relevantes

| Variable / propiedad | Descripción |
|----------------------|-------------|
| `DATABASE_URL` | JDBC URL (por defecto `jdbc:postgresql://localhost:5432/symplifica`) |
| `DATABASE_USER` / `DATABASE_PASSWORD` | Credenciales PostgreSQL |
| `OLLAMA_BASE_URL` | Base URL de Ollama (por defecto `http://localhost:11434`) |
| `OLLAMA_MODEL` | Modelo Ollama (por defecto `llama3.2`) |
| `NEWS_MAIL_TO` | Destinatario del digest (también puedes definir lista bajo `news.mail.recipients` en `application.yml`) |
| `NEWS_MAIL_FROM` | Remitente del correo |
| `MAIL_HOST` / `MAIL_PORT` | SMTP (por defecto `localhost:1025`, típico con MailHog) |

Panel de **JobRunr**: `http://localhost:8000` (puerto configurable con `JOBRUNR_DASHBOARD_PORT`).

## Ejecución local

1. Crea la base de datos en PostgreSQL y ajusta credenciales si hace falta.
2. Arranca Ollama y asegúrate de tener el modelo configurado.
3. Opcional: arranca un capturador SMTP en el puerto configurado.
4. Desde la raíz del proyecto:

```bash
mvn spring-boot:run
```

La API queda en `http://localhost:8080` por defecto (`SERVER_PORT`).

## Pruebas unitarias

No usan red, base de datos ni Ollama real (cliente RSS y `ChatModel`/`JavaMailSender` mockeados donde aplica).

```bash
mvn test
```

## Endpoints REST (bonus)

- `GET /api/users` — listado de usuarios (sin contraseña).
- `GET /api/news-job-logs` — últimas 50 ejecuciones del job de noticias.

## Documento PDF de entrega

El archivo de una página está en [docs/proyecto-symplifica-news.pdf](docs/proyecto-symplifica-news.pdf). Para regenerarlo (texto en Latin-1 / Helvetica):

```bash
python docs/generate_pdf.py
```


## Licencia

Código de muestra para la prueba técnica; uso acotado a evaluación salvo acuerdo en contrario.
