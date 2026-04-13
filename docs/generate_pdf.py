"""Genera docs/proyecto-symplifica-news.pdf (max. 1 pagina) para la entrega."""

from pathlib import Path

from fpdf import FPDF


def main() -> None:
    root = Path(__file__).resolve().parent
    out = root / "proyecto-symplifica-news.pdf"

    lines = [
        "Symplifica - symplifica-news (Java 25, Spring Boot 4.0.5, PostgreSQL 18, Flyway, JobRunr, LangChain4j Ollama, Spring Mail)",
        "",
        "Estructura de paquetes (com.symplifica.news):",
        "- config: propiedades de correo (news.mail), motor Thymeleaf para plantillas HTML de email.",
        "- entity / repository: modelo JPA y acceso a datos.",
        "- service: cliente HTTP RSS inyectable (RssHttpClient), parseo XML (RssXmlParser), resumen con ChatModel (LangChain4j), envio MIME (NewsMailService), orquestacion RSS->LLM->correo (NewsDigestOrchestrator).",
        "- job: JobRunr @Recurring cada hora (cron 0 * * * *).",
        "- web: REST de consulta y manejo de errores estructurado.",
        "",
        "Tablas Flyway:",
        "- usuarios: id, nombre, email, password_hash, activo, fecha_creacion, fecha_actualizacion (dominio de identidad basica).",
        "- news_job_log: auditoria de ejecuciones del job (titulos_count, resumen_preview, exito, mensaje_error).",
        "Relaciones: entidades independientes; el log no referencia usuario para mantener el job desacoplado del login.",
        "",
        "Decisiones tecnicas:",
        "- LLM: LangChain4j dev.langchain4j:langchain4j-ollama-spring-boot4-starter (sin HTTP directo a Ollama). Modelo configurable (OLLAMA_MODEL, por defecto llama3.2).",
        "- Job: JobRunr con almacenamiento JDBC compartido con Spring Data; si el feed no trae titulares no se llama al modelo ni se envia correo.",
        "- Email: plantilla templates/mail/news-digest.html; destinatarios y remitente via news.mail.* y variables NEWS_MAIL_*.",
        "- RSS: URL fija de la prueba en news.rss.url; en tests se mockea RssHttpClient (sin red).",
        "",
        "Bonus documentados: GET /api/users, GET /api/news-job-logs (ultimas 50), @RestControllerAdvice para IllegalArgumentException.",
    ]

    pdf = FPDF()
    pdf.set_margins(14, 14, 14)
    pdf.add_page()
    pdf.set_font("Helvetica", size=9)
    pdf.multi_cell(0, 4.2, "\n".join(lines))
    pdf.output(str(out))
    print("Escrito:", out)


if __name__ == "__main__":
    main()
