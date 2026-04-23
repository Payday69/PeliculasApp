package pablo.moreno.peliculasapp.viewmodels

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import pablo.moreno.peliculasapp.modelos.Pelicula
import pablo.moreno.peliculasapp.modelos.PeliculaRepositorio

class PeliculaViewModel(private val repositorio: PeliculaRepositorio) : ViewModel() {

    private val _peliculas: MutableState<List<Pelicula>> = mutableStateOf(emptyList())
    val peliculas: State<List<Pelicula>> = _peliculas

    init {
        actualizarLista()
    }

    private fun actualizarLista() {
        _peliculas.value = repositorio.getPeliculas()
    }

    fun agregarPelicula(pelicula: Pelicula) {
        repositorio.agregarPelicula(pelicula)
        actualizarLista()
    }

    fun editarPelicula(pelicula: Pelicula) {
        repositorio.editarPelicula(pelicula)
        actualizarLista()
    }

    fun eliminarPelicula(id: Int) {
        repositorio.eliminarPelicula(id)
        actualizarLista()
    }
}
