package pablo.moreno.peliculasapp.vistas

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import pablo.moreno.peliculasapp.modelos.Pelicula
import pablo.moreno.peliculasapp.viewmodels.PeliculaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeliculaScreen(viewModel: PeliculaViewModel) {
    val listaPeliculas = viewModel.peliculas.value
    var showAgregarDialog by remember { mutableStateOf(false) }
    var peliculaParaEditar by remember { mutableStateOf<Pelicula?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de Películas") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAgregarDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Película")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(listaPeliculas, key = { it.id }) { pelicula ->
                PeliculaCard(
                    pelicula = pelicula,
                    onLongClick = { peliculaParaEditar = pelicula },
                    onDeleteClick = { viewModel.eliminarPelicula(pelicula.id) }
                )
            }
        }

        if (showAgregarDialog) {
            AgregarPeliculaDialog(
                onDismiss = { showAgregarDialog = false },
                onConfirm = { nuevaPelicula ->
                    viewModel.agregarPelicula(nuevaPelicula)
                    showAgregarDialog = false
                },
                nextId = if (listaPeliculas.isEmpty()) 1 else listaPeliculas.maxOf { it.id } + 1
            )
        }

        peliculaParaEditar?.let { pelicula ->
            EditarPeliculaDialog(
                pelicula = pelicula,
                onDismiss = { peliculaParaEditar = null },
                onConfirm = { peliculaEditada ->
                    viewModel.editarPelicula(peliculaEditada)
                    peliculaParaEditar = null
                }
            )
        }
    }
}

@Composable
fun PeliculaCard(
    pelicula: Pelicula,
    onLongClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .pointerInput(Unit) {
                detectTapGestures(
                    onLongPress = { onLongClick() }
                )
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Mostrar Imagen
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .padding(end = 16.dp)
            ) {
                if (pelicula.imagenUri != null) {
                    AsyncImage(
                        model = pelicula.imagenUri,
                        contentDescription = pelicula.titulo,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else if (pelicula.imagenRes != null) {
                    Image(
                        painter = painterResource(id = pelicula.imagenRes),
                        contentDescription = pelicula.titulo,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = pelicula.titulo,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(text = pelicula.categoria, style = MaterialTheme.typography.bodySmall)
                Text(text = pelicula.duracion, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = pelicula.sinopsis,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2
                )
            }

            IconButton(onClick = onDeleteClick) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Composable
fun AgregarPeliculaDialog(onDismiss: () -> Unit, onConfirm: (Pelicula) -> Unit, nextId: Int) {
    var titulo by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var duracion by remember { mutableStateOf("") }
    var sinopsis by remember { mutableStateOf("") }
    var imagenUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imagenUri = uri
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Agregar Película") },
        text = {
            Column {
                OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") })
                OutlinedTextField(value = categoria, onValueChange = { categoria = it }, label = { Text("Categoría") })
                OutlinedTextField(value = duracion, onValueChange = { duracion = it }, label = { Text("Duración") })
                OutlinedTextField(value = sinopsis, onValueChange = { sinopsis = it }, label = { Text("Sinopsis") })
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { launcher.launch("image/*") }) {
                    Text(if (imagenUri == null) "Seleccionar Imagen" else "Imagen Seleccionada")
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (titulo.isNotBlank() && categoria.isNotBlank() && duracion.isNotBlank() && sinopsis.isNotBlank()) {
                        onConfirm(
                            Pelicula(
                                id = nextId,
                                titulo = titulo,
                                categoria = categoria,
                                duracion = duracion,
                                sinopsis = sinopsis,
                                imagenUri = imagenUri?.toString()
                            )
                        )
                    }
                }
            ) { Text("Confirmar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

@Composable
fun EditarPeliculaDialog(pelicula: Pelicula, onDismiss: () -> Unit, onConfirm: (Pelicula) -> Unit) {
    var titulo by remember { mutableStateOf(pelicula.titulo) }
    var categoria by remember { mutableStateOf(pelicula.categoria) }
    var duracion by remember { mutableStateOf(pelicula.duracion) }
    var sinopsis by remember { mutableStateOf(pelicula.sinopsis) }
    var imagenUri by remember { mutableStateOf(pelicula.imagenUri?.let { Uri.parse(it) }) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imagenUri = uri
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar Película") },
        text = {
            Column {
                OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") })
                OutlinedTextField(value = categoria, onValueChange = { categoria = it }, label = { Text("Categoría") })
                OutlinedTextField(value = duracion, onValueChange = { duracion = it }, label = { Text("Duración") })
                OutlinedTextField(value = sinopsis, onValueChange = { sinopsis = it }, label = { Text("Sinopsis") })
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { launcher.launch("image/*") }) {
                    Text("Cambiar Imagen")
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (titulo.isNotBlank() && categoria.isNotBlank() && duracion.isNotBlank() && sinopsis.isNotBlank()) {
                        onConfirm(
                            pelicula.copy(
                                titulo = titulo,
                                categoria = categoria,
                                duracion = duracion,
                                sinopsis = sinopsis,
                                imagenUri = imagenUri?.toString()
                            )
                        )
                    }
                }
            ) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
