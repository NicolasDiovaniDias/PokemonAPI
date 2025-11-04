package diovani.nicolas.pokemonAPI.Controllers;

import diovani.nicolas.pokemonAPI.Models.Pokemon;
import diovani.nicolas.pokemonAPI.Repositorys.PokemonRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pokemons")
public class PokemonController {
    public PokemonController(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    PokemonRepository pokemonRepository;
    @PostMapping
    public Pokemon GetPokemon(@RequestBody Pokemon pokemon){
        pokemonRepository.save(pokemon);
        return pokemon;
    }
}
