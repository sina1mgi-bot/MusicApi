package com.musicapi.repositorio;
import com.musicapi.model.Artista;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ArtistaRepositorio { //EJECUTA
    /*
    Repositorio se encarga de realizar la operación sobre los datos que se reciben.
     */

    private final List<Artista> artistas = new ArrayList<>();
    private long siguienteId = 0L;

    public List<Artista> getArtistas() {
        return artistas;
    }
    public Artista agregarArtista(Artista artista){
        siguienteId++;
        artista.setArtistaId(siguienteId);
        artistas.add(artista);
        return artista;
    }
    public Artista getArtistaConId(long artistaId){
        for (int i = 0; i < artistas.size(); i++){
            Artista artista = artistas.get(i);
            long idComparar = artista.getArtistaId();
            if (idComparar == artistaId){
                return artista;
            }
        }
        return null;
    }
    public Artista eliminarArtista(long idEliminarParam){
        for (int i =0; i<artistas.size(); i++){
            Artista artista = artistas.get(i);
            long idEliminar = artista.getArtistaId();
            if (idEliminar == idEliminarParam) {
                artistas.remove(i);
                return artista;
            }
        }
        return null;
    }
    public Artista actualizarArtista(long artistaId, Artista datosActualizar){
        for (int i = 0; i < artistas.size(); i++){
            Artista artistaEnLista = artistas.get(i);
            long idComparar = artistaEnLista.getArtistaId();
            if (artistaId == idComparar){
                artistaEnLista.setNombre(datosActualizar.getNombre());
                artistaEnLista.setSolitsta(datosActualizar.getSolitsta());
                artistaEnLista.setGeneroPrincipal(datosActualizar.getGeneroPrincipal());

                return artistaEnLista;
            }
        }
        return null;
    }
}
