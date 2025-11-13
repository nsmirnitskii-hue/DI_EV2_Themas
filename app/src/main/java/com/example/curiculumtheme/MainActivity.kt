package com.example.curiculumtheme

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.curiculumtheme.ui.theme.CuriculumThemeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CuriculumThemeTheme {
                var contentMe by remember { mutableStateOf(true) }

                if (contentMe) {
                    SplashScreen(onTimeout = { contentMe = false })
                } else {

                    applicacion()

            }
        }
    }
}
@Preview  // Permite previsualizar el componente en Android Studio
@OptIn(ExperimentalMaterial3Api::class)  // Habilita APIs experimentales de Material3
@Composable  // Indica que es una función componible de Jetpack Compose
fun applicacion() {
    val navController = rememberNavController()  // Crea y recuerda el controlador de navegación
    Scaffold(  // Componente que proporciona estructura básica de Material Design
        topBar = {  // Define la barra superior de la aplicación
            TopAppBar(  // Barra de aplicación superior de Material3
                title = {  // Contenido del título
                    Row(  // Disposición en fila para el título
                        modifier = Modifier.fillMaxWidth(),  // Ocupa todo el ancho disponible
                        horizontalArrangement = Arrangement.SpaceBetween,  // Espacia elementos entre extremos
                        verticalAlignment = Alignment.CenterVertically  // Centra verticalmente
                    ) {
                        Text("About Me")  // Texto del título
                        setButton()  // Llama a la función del botón compartir
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(  // Configura colores de la barra
                    containerColor = MaterialTheme.colorScheme.primaryContainer,  // Color de fondo
                    titleContentColor = MaterialTheme.colorScheme.primary  // Color del texto
                )
            )
        },
        bottomBar = {  // Define la barra inferior
            BottomAppBar(  // Barra de aplicación inferior
                containerColor = MaterialTheme.colorScheme.primaryContainer  // Color de fondo
            ) {
                BottomNavBar(navController)  // Inserta la barra de navegación inferior
            }
        }
    ) { innerPadding ->  // Recibe el padding calculado por Scaffold
        Column(  // Columna principal del contenido
            modifier = Modifier
                .padding(innerPadding)  // Aplica el padding del Scaffold
                .fillMaxSize()  // Ocupa todo el espacio disponible
                .padding(16.dp),  // Añade padding adicional
            horizontalAlignment = Alignment.CenterHorizontally,  // Centra horizontalmente
            verticalArrangement = Arrangement.Top  // Alinea contenido en la parte superior
        ) {
            NavHost(  // Contenedor de navegación
                navController = navController,  // Controlador de navegación
                startDestination = "home"  // Pantalla inicial
            ) {
                composable("home") { contentMe(navController) }  // Define pantalla Home
                composable("info") { InfoScrim(navController) }  // Define pantalla Info
                composable("galery") { GaleryScrim(navController) }  // Define pantalla Galería
                composable("ajustes") { AjustesScrim(navController) }  // Define pantalla Ajustes
            }
        }
    }
}
@Composable  // Indica que es una función componible
fun setButton() {
    val context = LocalContext.current  // Obtiene el contexto actual de la aplicación
    Row(  // Disposición en fila
        modifier = Modifier.fillMaxWidth()  // Ocupa todo el ancho
            .padding(horizontal = 16.dp),  // Añade padding horizontal
        horizontalArrangement = Arrangement.SpaceBetween,  // Espacia elementos
        verticalAlignment = Alignment.CenterVertically  // Centra verticalmente
    ) {
        Button(  // Crea un botón clickeable
            onClick = {  // Acción al hacer click
                val intent = Intent(Intent.ACTION_SEND).apply {  // Crea intent para compartir
                    type = "text/plain"  // Tipo de contenido a compartir
                    putExtra(Intent.EXTRA_TEXT, "Prueba numero X")  // Texto a compartir
                }
                context.startActivity(Intent.createChooser(intent, "Compartir con"))  // Abre selector para compartir
            }
        ) {
            Icon(  // Icono dentro del botón
                Icons.Default.Share,  // Icono de compartir de Material Icons
                contentDescription = "Mandar a "  // Descripción para accesibilidad
            )
        }
    }
}
@Composable  // Indica que es una función componible
fun BottomNavBar(navController: NavController) {  // Recibe el controlador de navegación como parámetro
    NavigationBar {  // Barra de navegación inferior de Material3
        NavigationBarItem(  // Primer ítem de navegación - Home
            icon = {  // Icono del ítem
                Icon(
                    Icons.Default.Home,  // Icono de casa
                    contentDescription = "Home"  // Descripción para accesibilidad
                )
            },
            selected = navController.currentBackStackEntry?.destination?.route == "home",  // Verifica si está seleccionado
            onClick = {  // Acción al hacer click
                navController.navigate("home") {  // Navega a la pantalla Home
                    popUpTo(navController.graph.startDestinationId) { saveState = true }  // Configura comportamiento de pila
                    launchSingleTop = true  // Evita múltiples instancias
                    restoreState = true  // Restaura estado si existe
                }
            }
        )
        NavigationBarItem(  // Segundo ítem - Info
            icon = {
                Icon(
                    Icons.Default.Info,  // Icono de información
                    contentDescription = "Info"
                )
            },
            selected = navController.currentBackStackEntry?.destination?.route == "info",  // Verifica selección
            onClick = {
                navController.navigate("info") {  // Navega a Info
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
        NavigationBarItem(  // Tercer ítem - Galería
            icon = {
                Icon(
                    Icons.Default.Star,  // Icono de estrella
                    contentDescription = "Galery"
                )
            },
            selected = navController.currentBackStackEntry?.destination?.route == "galery",  // Verifica selección
            onClick = {
                navController.navigate("galery") {  // Navega a Galería
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
        NavigationBarItem(  // Cuarto ítem - Ajustes
            icon = {
                Icon(
                    Icons.Default.Settings,  // Icono de ajustes
                    contentDescription = "Ajustes"
                )
            },
            selected = navController.currentBackStackEntry?.destination?.route == "ajustes",  // Verifica selección
            onClick = {
                navController.navigate("ajustes") {  // Navega a Ajustes
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
    }
}

@Composable
fun contentMe(navController: NavController) {
    LazyColumn(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Image(
                painter = painterResource(R.drawable.perfil),
                contentDescription = "Perfil",
                modifier = Modifier
                    .clip(CircleShape)
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
                    .padding(8.dp)
                    .size(220.dp)
            )
            Text(
                text = "Nikolai Smirnitskii",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Tengo 24 años, vivo en Basauri, me gusta andar y salir para hacer lo que sea con mis amigos",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium
            )

            // El resto de tu contenido permanece igual...
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape),
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    painter = painterResource(R.drawable.sport),
                    contentDescription = "Sport",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Sport",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(text = "Cuando tengo tiempo voy a nadar unos cuantos kilómetros")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape),
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    painter = painterResource(R.drawable.birrete),
                    contentDescription = "Estudios",
                    modifier = Modifier.size(80.dp)
                        .clip(CircleShape)
                )
                Column {
                    Text(
                        text = "Estudios",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(text = "AHora mismo estoy en grado superior")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape),
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    painter = painterResource(R.drawable.food),
                    contentDescription = "Comida",
                    modifier = Modifier.size(80.dp)
                        .clip(CircleShape)
                )
                Column {
                    Text(
                        text = "Comida",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(text = "No tengo una comida que me gusta mas que todas, pero me gustan mucho las sopas")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape),
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    painter = painterResource(R.drawable.hobby),
                    contentDescription = "Hobby",
                    modifier = Modifier.size(80.dp)
                        .clip(CircleShape)
                )
                Column {
                    Text(
                        text = "Hobby",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(text = "Me gusta ver los series o animes")
                }
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.git),
                    contentDescription = "GIT",
                    modifier = Modifier.size(80.dp)
                        .clip(CircleShape)
                )
                Image(
                    painter = painterResource(R.drawable.instagram),
                    contentDescription = "Instagramm",
                    modifier = Modifier.size(80.dp)
                        .clip(CircleShape)
                )
                Image(
                    painter = painterResource(R.drawable.x),
                    contentDescription = "X",
                    modifier = Modifier.size(80.dp)
                        .clip(CircleShape)
                )
            }
        }
    }
}
}

