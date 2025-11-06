    package diovani.nicolas.pokemonAPI.Models;

    import jakarta.persistence.*;
    import lombok.*;

    import java.util.Set;
    @Getter
    @Setter
    @NoArgsConstructor
    @Entity
    @Table(name = "pokemons")
    public class Pokemon {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id")
        private Long id ;

        @Column(name = "nome")
        private String nome;

        @Column(name = "tipo")
        @JoinColumn(name = "pk_tipo")
        @ManyToMany
        private Set<TipoPokemon> tipo;

        @Column(name = "altura")
        private float altura;

        @Column(name = "peso")
        private float peso;
    }
