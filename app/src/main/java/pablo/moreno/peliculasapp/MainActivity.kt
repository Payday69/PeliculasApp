package pablo.moreno.peliculasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import pablo.moreno.peliculasapp.modelos.PeliculaRepositorio
import pablo.moreno.peliculasapp.ui.theme.PeliculasAppTheme
import pablo.moreno.peliculasapp.viewmodels.PeliculaViewModel
import pablo.moreno.peliculasapp.viewmodels.PeliculaViewModelFactory
import pablo.moreno.peliculasapp.vistas.PeliculaScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PeliculasAppTheme {
                val repositorio = PeliculaRepositorio()
                val factory = PeliculaViewModelFactory(repositorio)
                val viewModel: PeliculaViewModel = viewModel(factory = factory)

                PeliculaScreen(viewModel = viewModel)
            }
        }
    }
}
