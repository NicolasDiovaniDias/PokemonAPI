package diovani.nicolas.pokemonAPI.Controllers;

import diovani.nicolas.pokemonAPI.Models.Pokemon;
import diovani.nicolas.pokemonAPI.Repositorys.PokemonRepository;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/pokemons")
public class PokemonController {
    public PokemonController(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    PokemonRepository pokemonRepository;
    @PostMapping
    public Pokemon PostPokemon(@RequestBody Pokemon pokemon){
        pokemonRepository.save(pokemon);
        return pokemon;
    }

    @GetMapping("{id}")
    public Pokemon GetPokemon(@PathVariable("id") Long id){

        return pokemonRepository.findById(id).orElse(null);
    }
    @GetMapping("/all")
    public List<Pokemon> GetAll(){
        return pokemonRepository.findAll();
    }
}
