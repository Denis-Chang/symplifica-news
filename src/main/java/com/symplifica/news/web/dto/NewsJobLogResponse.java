package com.symplifica.news.web.dto;

import com.symplifica.news.entity.NewsJobLog;
import java.time.Instant;

public record NewsJobLogResponse(
        Long id,
        Instant ejecutadoEn,
        int titulosCount,
        String resumenPreview,
        boolean exito,
        String mensajeError) {

    public static NewsJobLogResponse fromEntity(NewsJobLog e) {
        return new NewsJobLogResponse(
                e.getId(),
                e.getEjecutadoEn(),
                e.getTitulosCount(),
                e.getResumenPreview(),
                e.isExito(),
                e.getMensajeError());
    }
}
