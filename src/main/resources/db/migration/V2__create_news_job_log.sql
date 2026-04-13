CREATE TABLE news_job_log (
    id BIGSERIAL PRIMARY KEY,
    ejecutado_en TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    titulos_count INTEGER NOT NULL DEFAULT 0,
    resumen_preview VARCHAR(500),
    exito BOOLEAN NOT NULL,
    mensaje_error TEXT
);

CREATE INDEX idx_news_job_log_ejecutado ON news_job_log (ejecutado_en DESC);
