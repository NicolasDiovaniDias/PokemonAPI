create table pokemons(
    id BIGINT PRIMARY KEY GENERATED AS IDENTITY,
    nome varchar(255) not null,
    altura NUMERIC(18,2),
    peso NUMERIC(18,2)
)