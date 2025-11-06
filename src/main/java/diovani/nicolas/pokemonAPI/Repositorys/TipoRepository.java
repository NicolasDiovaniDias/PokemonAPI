package diovani.nicolas.pokemonAPI.Repositorys;

import diovani.nicolas.pokemonAPI.Models.TipoPokemon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoRepository extends JpaRepository<TipoPokemon, Long> {
}
