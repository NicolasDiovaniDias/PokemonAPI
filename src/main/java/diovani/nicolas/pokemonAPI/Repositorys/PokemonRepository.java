package diovani.nicolas.pokemonAPI.Repositorys;

import diovani.nicolas.pokemonAPI.Models.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {
}