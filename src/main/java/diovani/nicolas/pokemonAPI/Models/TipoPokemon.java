package diovani.nicolas.pokemonAPI.Models;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "Tipos")
public class TipoPokemon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "tipo")
    private Set<Pokemon> pokemons;
    enum NomeTipo{
        FANTASMA,
        METAL,
        DRAGAO,
        PEDRA,
        TERRA,
        FOGO,
        AGUA,
        PLANTA,
        ELETRICO,
        FADA,
        NORMAL,
        LUTADOR,
        ESCURIDAO,
        INSETO,
        PISIQUICO,
        GELO,
        VENENOSO
    }
}
