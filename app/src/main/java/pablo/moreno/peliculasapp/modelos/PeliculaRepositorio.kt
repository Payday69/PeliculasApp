package pablo.moreno.peliculasapp.modelos

class PeliculaRepositorio {
    fun getPeliculas(): List<Pelicula> {
        return listOf(
            Pelicula(
                id = 1,
                titulo = "Qué pasó ayer",
                categoria = "Comedia",
                duracion = "1h 40min",
                sinopsis = "Tres amigos se despiertan de una despedida de soltero en Las Vegas sin recordar nada de la noche anterior y con el novio desaparecido."
            ),
            Pelicula(
                id = 2,
                titulo = "El Padrino",
                categoria = "Crimen/Drama",
                duracion = "2h 55min",
                sinopsis = "El envejecido patriarca de una dinastía del crimen organizado transfiere el control de su imperio clandestino a su reacio hijo."
            ),
            Pelicula(
                id = 3,
                titulo = "Gladiador",
                categoria = "Acción/Drama",
                duracion = "2h 35min",
                sinopsis = "Un ex general romano intenta vengarse del corrupto emperador que asesinó a su familia y lo envió a la esclavitud."
            ),
            Pelicula(
                id = 4,
                titulo = "Pulp Fiction",
                categoria = "Crimen",
                duracion = "2h 34min",
                sinopsis = "Las vidas de dos sicarios de la mafia, un boxeador, la esposa de un gánster y un par de bandidos se entrelazan en cuatro historias de violencia y redención."
            ),
            Pelicula(
                id = 5,
                titulo = "Star Wars: Una Nueva Esperanza",
                categoria = "Ciencia Ficción/Aventura",
                duracion = "2h 1min",
                sinopsis = "Luke Skywalker se une a las fuerzas de la Alianza Rebelde para rescatar a la Princesa Leia y salvar a la galaxia de los siniestros planes del Imperio Galáctico."
            )
        )
    }
}
