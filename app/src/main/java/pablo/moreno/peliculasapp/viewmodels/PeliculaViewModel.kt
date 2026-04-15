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
        cargarPeliculas()
    }

    private fun cargarPeliculas() {
        _peliculas.value = repositorio.getPeliculas()
    }
}
