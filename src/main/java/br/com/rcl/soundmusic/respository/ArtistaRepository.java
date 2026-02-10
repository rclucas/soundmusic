package br.com.rcl.soundmusic.respository;

import br.com.rcl.soundmusic.model.Artista;
import br.com.rcl.soundmusic.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    Optional<Artista> findByNomeContainingIgnoreCase(String nome);

    @Query("select m from Artista a Join a.musicas m where a.nome ilike %:nome%")
    List<Musica> buscaMusicasPorArtista(String nome);
}
