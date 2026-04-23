package pablo.moreno.peliculasapp.modelos

data class Pelicula(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val duracion: String,
    val sinopsis: String,
    val imagenRes: Int? = null,
    val imagenUri: String? = null
)
