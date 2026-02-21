package com.musicapi.servicio;
import com.musicapi.model.Artista;
import com.musicapi.repositorio.ArtistaRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ArtistaServicio { //DECIDE
    /*
    Servicio válida que la acción sea correcta y posible. Si la validación es correcta, servicio llama a repositorio.
     */

    private final ArtistaRepositorio artistaRepositorio;

    public ArtistaServicio(ArtistaRepositorio artistaRepositorio){
        this.artistaRepositorio = artistaRepositorio;
    }

    public List<Artista> getArtistas(){
        return artistaRepositorio.getArtistas();
    }

    public Artista agregarArtista(Artista artista){
        return artistaRepositorio.agregarArtista(artista);
    }

    public Artista getArtistaConId(long artistaId){
        return artistaRepositorio.getArtistaConId(artistaId);
    }

    public Artista eliminarArtista(long artistaId){
        return artistaRepositorio.eliminarArtista(artistaId);
    }
    public Artista actualizarArtista(long artistaId, Artista datosActualizar){
        return artistaRepositorio.actualizarArtista(artistaId, datosActualizar);
    }
}
