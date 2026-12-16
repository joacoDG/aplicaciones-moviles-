[readme (2).md](https://github.com/user-attachments/files/35755568/readme.2.md)
# Aplicación Móvil de Gestión Interna y Documental - Área Salud CMQ (`CMQSalud`)

**Asignatura:** Desarrollo de Aplicaciones Móviles (DSY1105)  
**Institución:** Duoc UC - Sede Quilpué  
**Organización Beneficiaria:** Corporación Municipal de Quilpué (CMQ) - Área Salud  
**Docente:** Bastián Lisperguer  

---

## 👥 Integrantes del Equipo
* **Integrante 1:** Joaquín Allendes
* **Integrante 2:** Benjamín Molina

---

## 📌 Problemática
El Área de Salud de la Corporación Municipal de Quilpué (CMQ) administra múltiples establecimientos de Atención Primaria de Salud (APS) como CESFAM y CECOSF. La gestión operativa y documental de los funcionarios presenta dificultades en la centralización de expedientes, tiempos de consulta de turnos y difusión oportuna de comunicados internos.

---

## 🎯 Objetivo General
Desarrollar una aplicación móvil nativa para Android que permita a los funcionarios de la red APS de Quilpué digitalizar y respaldar expedientes documentales de forma local, además de consultar en tiempo real sus horarios de turno y avisos internos mediante integración con servicios REST.

---

## ✨ Funcionalidades Principales
* **Gestión Documental Local (Room + Cámara):** Registro, listado y edición de documentos con almacenamiento persistente en SQLite mediante **Room** e integración con la **cámara del dispositivo** para captura de respaldo fotográfico.
* **Consulta de Horarios y Turnos (API REST):** Visualización de turnos asignados por área y jornada, con indicadores visuales según el tipo de turno (mañana, tarde, noche).
* **Avisos Internos (API REST):** Módulo de comunicados institucionales con clasificación visual por nivel de prioridad (*Alta*, *Media*, *Normal*).
* **Manejo Reactivo de Estados:** Gestión de estados de **Cargando**, **Datos** y **Error** (con opción de reintento) mediante `StateFlow` y `UiState`.

---

## 🌐 Integración con Servicios Externos (API REST)
La aplicación consume servicios externos mediante **Retrofit** y **Gson** utilizando el método HTTP **`GET`** de forma asíncrona con corrutinas (`viewModelScope`):

* **Base URL:** `https://6b0c0f2f4c1437f1e514b601.mockapi.io/`
* **Endpoints:**
  * `@GET("horarios")` $\rightarrow$ Obtiene el listado de turnos (`List<Horario>`).
  * `@GET("avisos")` $\rightarrow$ Obtiene el listado de comunicados (`List<Aviso>`).

---

## 🛠️ Tecnologías y Herramientas Utilizadas
* **Lenguaje:** Kotlin
* **Interfaz de Usuario:** Jetpack Compose + Material 3
* **Arquitectura:** MVVM (Model-View-ViewModel) con `StateFlow` y `UiState`
* **Navegación:** Jetpack Navigation Compose
* **Persistencia Local:** Room Database (SQLite)
* **Consumo de API:** Retrofit 2 + Gson Converter + Corrutinas
* **Recursos Nativos:** Cámara del dispositivo (`FileProvider`)
* **Pruebas Unitarias:** JUnit 4
* **Control de Versiones:** Git / GitHub

---

## 📁 Estructura del Proyecto
```text
cl.duoc.cmqsalud/
├── data/
│   ├── model/         # Modelos de datos (Horario, Aviso, Documento)
│   ├── remote/        # ApiService (@GET) y RetrofitClient (Base URL)
│   └── repository/    # Repositorios para desacoplar fuentes de datos
├── viewmodel/         # ViewModels (HorarioViewModel, AvisoViewModel) y UiState
├── ui/theme/          # Paleta de colores clínicos y tipografía Material 3
├── MainActivity.kt    # Punto de entrada y grafo de navegación Compose
├── MainScreen.kt      # Menú principal con tarjetas Material 3
├── HorariosScreen.kt  # Pantalla de consulta de turnos
├── AvisosScreen.kt    # Pantalla de avisos internos
└── test/              # Pruebas unitarias locales (HorarioValidatorTest.kt)
```

---

## 🧪 Pruebas Unitarias
El proyecto cuenta con pruebas unitarias automatizadas implementadas con **JUnit 4** en `HorarioValidatorTest.kt`, validando casos válidos, inválidos y de borde sobre las reglas de negocio de horarios.

---

## 📦 Compilación y APK Firmado (`release`)
* **Generación:** APK firmado en variante `release` mediante **Keystore** propio (`.jks`) desde Android Studio (`Build > Generate Signed App Bundle or APK`).
* **Seguridad:** Tanto los artefactos compilados (`*.apk`) como el archivo de llaves privadas (`*.jks`) están excluidos del control de versiones mediante `.gitignore`.
