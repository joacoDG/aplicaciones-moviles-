package cl.duoc.cmqsalud // Asegúrate de que este sea tu paquete correcto

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarDocumentoScreen(navController: NavController, idDocumento: String) {
    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val dao = db.documentoDao()
    val coroutineScope = rememberCoroutineScope()

    var documentoOriginal by remember { mutableStateOf<Documento?>(null) }

    // Variables para guardar lo que el usuario escribe
    var nombre by remember { mutableStateOf("") }
    var caso by remember { mutableStateOf("") }

    // Convertimos el ID de String a Int
    val id = idDocumento.toIntOrNull() ?: 0

    // Cargar los datos del documento al abrir la pantalla
    LaunchedEffect(id) {
        val doc = dao.obtenerDocumentoPorId(id)
        if (doc != null) {
            documentoOriginal = doc
            nombre = doc.nombre
            caso = doc.caso
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar documento", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF33B5FF))
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Modificar datos:", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del documento") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = caso,
                onValueChange = { caso = it },
                label = { Text("Caso") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (nombre.isNotBlank() && caso.isNotBlank()) {
                        coroutineScope.launch { // <-- Esto es lo que faltaba
                            documentoOriginal?.let { docOriginal ->
                                val documentoActualizado = docOriginal.copy(nombre = nombre, caso = caso)
                                dao.actualizarDocumento(documentoActualizado)
                                Toast.makeText(context, "Documento actualizado", Toast.LENGTH_SHORT).show()
                                navController.navigateUp()
                            }
                        }
                    } else {
                        Toast.makeText(context, "No deje campos vacíos", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF33B5FF))
            ) {
                Text("Guardar cambios", fontSize = 18.sp, color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}