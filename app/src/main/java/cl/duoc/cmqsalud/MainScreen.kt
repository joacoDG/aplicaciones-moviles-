package cl.duoc.cmqsalud

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController,
    nombreUsuario: String = "Usuario", // Pasa tu variable de nombre aquí
    rolUsuario: String = "paciente" ,   // Pasa tu variable de rol aquí
    onGoToHorarios: () -> Unit = { navController.navigate("horarios") }
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(300.dp),
                drawerContainerColor = Color.White
            ) {
                // Cabecera del Menú Lateral[cite: 52]
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Perfil",
                        modifier = Modifier.size(80.dp),
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("nombre: $nombreUsuario", fontSize = 16.sp, color = Color.Black)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Rut: $rolUsuario", fontSize = 16.sp, color = Color.Black)
                    }
                }

                HorizontalDivider(thickness = 1.dp, color = Color.Black)

                // Botón Cerrar Sesión[cite: 52]
                TextButton(
                    onClick = {
                        // Quita los // y pon el nombre exacto de tu pantalla de login
                        navController.navigate("login") {
                            popUpTo(0) // Esto borra el historial para que no pueda volver atrás con el botón del celular
                        }
                    },
                    modifier = Modifier.padding(start = 16.dp, top = 8.dp)
                ) {
                    Text("cerrar sesion", color = Color.Black, fontSize = 16.sp)
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                // Barra Superior Celeste[cite: 51]
                TopAppBar(
                    title = {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Text(
                                text = "CMD SALUD",
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.Black)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF4FC3F7) // Color celeste de tu diseño
                    )
                )
            }
        ) { paddingValues ->
            // Contenido Principal (Botones Grises)[cite: 51]
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // 1. Contratos
                BotonMenuPrincipal(
                    titulo = "Contratos",
                    subtitulo = "Próximamente disponible",
                    icono = Icons.Default.Info,
                    habilitado = false,
                    onClick = {}
                )

                // 2. Horarios
                BotonMenuPrincipal(
                    titulo = "Horarios",
                    subtitulo = "Consulta turnos y áreas asignadas",
                    icono = Icons.Default.DateRange,
                    onClick = onGoToHorarios
                )

                // 3. Registrar documentos
                BotonMenuPrincipal(
                    titulo = "Registrar documentos",
                    subtitulo = "Gestión y carga de archivos",
                    icono = Icons.Default.Edit,
                    onClick = { navController.navigate("documentos/$rolUsuario") }
                )

                // 4. Avisos Internos
                BotonMenuPrincipal(
                    titulo = "Avisos internos",
                    subtitulo = "Comunicados y alertas del centro",
                    icono = Icons.Default.Notifications,
                    onClick = { navController.navigate("avisos") }
                )
            }
        }
    }
}

// Componente reutilizable para crear los botones grises idénticos a tu diseño
@Composable
fun BotonMenuPrincipal(
    titulo: String,
    subtitulo: String? = null,
    icono: ImageVector,
    habilitado: Boolean = true,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        enabled = habilitado,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = titulo,
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                if (!subtitulo.isNullOrBlank()) {
                    Text(
                        text = subtitulo,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (habilitado) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Ir",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}