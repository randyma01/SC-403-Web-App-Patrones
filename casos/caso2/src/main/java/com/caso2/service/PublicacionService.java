package com.caso2.service;

import com.caso2.domain.Publicacion;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class PublicacionService {

    public List<Publicacion> listaPublicaciones = new ArrayList<>();

    public PublicacionService() {
        listaPublicaciones.add(new Publicacion(1, "Patrones de Diseño en Java", 320));
        listaPublicaciones.add(new Publicacion(2, "Spring Boot y Seguridad Web", 245));
    }

    public void save(Publicacion publicacion) {
        var indice = -1;
        for (var p : listaPublicaciones) {
            indice++;
            if (Objects.equals(p.getIdPublicacion(), publicacion.getIdPublicacion())) {
                listaPublicaciones.remove(indice);
                break;
            }
        }
        listaPublicaciones.add(publicacion);
    }

    public void delete(Publicacion publicacion) {
        int indice = -1;
        for (var p : listaPublicaciones) {
            indice++;
            if (Objects.equals(p.getIdPublicacion(), publicacion.getIdPublicacion())) {
                listaPublicaciones.remove(indice);
                break;
            }
        }
    }

    public Publicacion getPublicacion(Publicacion publicacion) {
        for (var p : listaPublicaciones) {
            if (Objects.equals(p.getIdPublicacion(), publicacion.getIdPublicacion())) {
                return p;
            }
        }
        return null;
    }

    public List<Publicacion> getPublicaciones() {
        return listaPublicaciones;
    }
}
