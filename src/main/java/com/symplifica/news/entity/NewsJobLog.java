package com.symplifica.news.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "news_job_log")
public class NewsJobLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ejecutado_en", nullable = false)
    private Instant ejecutadoEn = Instant.now();

    @Column(name = "titulos_count", nullable = false)
    private int titulosCount;

    @Column(name = "resumen_preview", length = 500)
    private String resumenPreview;

    @Column(nullable = false)
    private boolean exito;

    @Column(name = "mensaje_error")
    private String mensajeError;

    public Long getId() {
        return id;
    }

    public Instant getEjecutadoEn() {
        return ejecutadoEn;
    }

    public void setEjecutadoEn(Instant ejecutadoEn) {
        this.ejecutadoEn = ejecutadoEn;
    }

    public int getTitulosCount() {
        return titulosCount;
    }

    public void setTitulosCount(int titulosCount) {
        this.titulosCount = titulosCount;
    }

    public String getResumenPreview() {
        return resumenPreview;
    }

    public void setResumenPreview(String resumenPreview) {
        this.resumenPreview = resumenPreview;
    }

    public boolean isExito() {
        return exito;
    }

    public void setExito(boolean exito) {
        this.exito = exito;
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public void setMensajeError(String mensajeError) {
        this.mensajeError = mensajeError;
    }
}
