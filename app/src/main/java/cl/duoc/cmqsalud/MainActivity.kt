package cl.duoc.cmqsalud

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cl.duoc.cmqsalud.ui.theme.CMQSaludTheme
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.filled.ExitToApp
import androidx.navigation.NavController
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.material.icons.filled.ArrowBack

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CMQSaludTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val dao = db.documentoDao()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController)
        }
        composable("main/{nombreUsuario}/{rutUsuario}/{cargoUsuario}") { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombreUsuario") ?: ""
            val rut = backStackEntry.arguments?.getString("rutUsuario") ?: ""
            val cargo = backStackEntry.arguments?.getString("cargoUsuario") ?: "Empleado"

            MainScreen(
                navController = navController,
                nombreUsuario = nombre,
                rutUsuario = rut,
                cargoUsuario = cargo
            )
        }
        composable("documentos/{rutUsuario}") { backStackEntry ->
            // 1. Rescatamos el RUT que viene en la ruta de navegación
            val rut = backStackEntry.arguments?.getString("rutUsuario") ?: ""

            // 2. Se lo entregamos a la pantalla
            RegistroDocumentoScreen(navController = navController, rutUsuario = rut)
        }
        composable("ingresar_documento/{rutUsuario}") { backStackEntry ->
            // Leemos el rut desde la ruta de navegación
            val rutUsuario = backStackEntry.arguments?.getString("rutUsuario") ?: ""

            IngresarDocumentoScreen(
                navController = navController,
                dao = dao,
                rutUsuarioLogueado = rutUsuario
            )
        }
        composable("editar_documento/{idDocumento}") { backStackEntry ->
            // 1. Rescatamos el ID del documento que viene en la ruta
            val idString = backStackEntry.arguments?.getString("idDocumento") ?: ""

            // Si tu ID en la base de datos es de tipo numérico (Int), conviértelo así:
            // val id = idString.toIntOrNull() ?: 0

            // 2. Llamamos a la pantalla de edición y le pasamos el ID
            // (Asegúrate de usar el nombre exacto de la función de tu pantalla de edición)
            EditarDocumentoScreen(navController = navController, idDocumento = idString)


        }

        composable("horarios") {
            HorariosScreen(
                onVolver = { navController.popBackStack() }
            )
        }

        composable("avisos") {
            AvisosScreen(
                onVolver = { navController.popBackStack() }
            )
        }
    }
}