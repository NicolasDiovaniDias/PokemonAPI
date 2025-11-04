package diovani.nicolas.pokemonAPI.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "/pokemons")
public class Pokemon {
    @Id
    @Column(name = "id")
    private Long Id;
    @Column(name = "nome")
    private String nome;
    @Column(name = "tipo")
    private Tipo tipo;
}
