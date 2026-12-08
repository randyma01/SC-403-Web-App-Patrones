package com.caso2.domain;

import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Publicacion {

    private int idPublicacion;
    private String titulo;
    private int paginas;
    private Date fechaPublicacion;

    public Publicacion(int idPublicacion, String titulo, int paginas) {
        this.idPublicacion = idPublicacion;
        this.titulo = titulo;
        this.paginas = paginas;
        this.fechaPublicacion = new Date();
    }

    public String getFechaPublicacion() {
        if (fechaPublicacion == null) {
            return "";
        }
        Format formatter = new SimpleDateFormat("yyyy-MM-dd");
        return formatter.format(fechaPublicacion);
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = getDateFormat("yyyy-MM-dd", fechaPublicacion);
    }

    private Date getDateFormat(String formatPattern, String date) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat(formatPattern);
            return formatter.parse(date);
        } catch (ParseException ex) {
            Logger.getLogger(Publicacion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
}
