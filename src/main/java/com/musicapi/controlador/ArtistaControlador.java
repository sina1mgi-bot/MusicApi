package com.musicapi.controlador;
import com.musicapi.model.Artista;
import com.musicapi.servicio.ArtistaServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/artistas")
public class ArtistaControlador { //COORDINA

    /*
    Controller recibe las peticiones del usuario, se obtienen los datos necesarios de la ruta o el body. Luego delega la petición a servicio.
     */

    private final ArtistaServicio artistaServicio;

    public ArtistaControlador(ArtistaServicio artistaServicio){
        this.artistaServicio = artistaServicio;
    }

    @GetMapping
    public ResponseEntity<List<Artista>> getArtistas(){
        List<Artista> artistas = artistaServicio.getArtistas();
        return new ResponseEntity<>(artistas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Artista> agregarArtista(@RequestBody Artista artista){
        Artista artistaNuevo = artistaServicio.agregarArtista(artista);
        return new ResponseEntity<>(artistaNuevo, HttpStatus.CREATED);
    }
    @GetMapping("/{artistaId}")
    public ResponseEntity<Artista> getArtistaConId(@PathVariable long artistaId){
        Artista artista = artistaServicio.getArtistaConId(artistaId);

        if (artista == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(artista, HttpStatus.OK);
    }

    @DeleteMapping("/{artistaId}")
    public ResponseEntity<Artista> eliminarArtista(@PathVariable long artistaId){
        Artista artistaEliminado = artistaServicio.eliminarArtista(artistaId);
        if (artistaEliminado == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        artistaServicio.eliminarArtista(artistaId);
        return new ResponseEntity<>(artistaEliminado, HttpStatus.OK);
    }

    @PutMapping("/{artistaId}")
    public ResponseEntity<Artista> actualizarArtista(@PathVariable long artistaId, @RequestBody Artista datosActualizar){
        Artista artistaActualizado = artistaServicio.actualizarArtista(artistaId, datosActualizar);
        if (artistaActualizado == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(artistaActualizado, HttpStatus.OK);
    }

}