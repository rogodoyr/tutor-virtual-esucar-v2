<div align="center">

# 🎓 Tutor Virtual ESUCAR

### Asistente movil para Trabajo de Titulo — Escuela de Suboficiales de Carabineros de Chile

**Kotlin · Jetpack Compose · Material 3 · Arquitectura MVVM**

<br>

![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.02.01-4285F4?logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-UI-000000?logo=materialdesign&logoColor=white)
![Android](https://img.shields.io/badge/Android-SDK%2037-3DDC84?logo=android&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24-3DDC84?logo=android&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-9.6.0-02303A?logo=gradle&logoColor=white)

![Room](https://img.shields.io/badge/Room%20(SQLite)-2.8.5-003B57?logo=sqlite&logoColor=white)
![DataStore](https://img.shields.io/badge/DataStore-1.3.0-00599C?logo=kotlin&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit%204-4.13.2-25A162?logo=junit5&logoColor=white)
![Tests](https://img.shields.io/badge/tests-38%20passed-4CAF50?logo=cachet&logoColor=white)
![Duoc UC](https://img.shields.io/badge/Duoc%20UC-DSY1105-1A2B5C)

</div>

---

## 🧩 El problema que resuelve

Los estudiantes de **Trabajo de Titulo I, II y III** carecen de una herramienta movil que les
permita consultar la guia metodologica, resolver dudas de formato y citacion, y llevar el
control de sus entregas fuera del aula. Esta app funciona como **tutor virtual** que guia paso
a paso el proceso y reduce las consultas repetitivas a los profesores guia.

## ✨ Funcionalidades

| | Funcionalidad | Implementacion |
|---|---|---|
| 🔐 | **Acceso institucional** | Login y registro validados con perfiles (estudiante / profesor guia), correos solo `@esucar.cl`, contrasena segura (letra + numero + caracter especial), cifrada SHA-256 + salt, y sesion persistida |
| 🎨 | **Diseno Material 3** | Tema claro/oscuro con paleta institucional, NavigationBar, Cards, TopAppBar |
| 🧭 | **Navegacion funcional** | Navigation Compose con transiciones animadas entre pantallas |
| 📝 | **Formularios validados** | Formulario de entregable y de perfil, con mensajes de error por campo, datos institucionales con opciones predefinidas y seleccion multiple de items concretos |
| ✅ | **Validaciones desacopladas** | Logica centralizada en `domain/validation` (Validadores, ValidadorEntregable, ValidadorPerfil), probada con JUnit |
| 🏗️ | **Gestion de estado** | MVVM: ViewModels + StateFlow + repositorios |
| 💾 | **Almacenamiento local** | Room (entregables y usuarios) + DataStore (perfil y ajustes) — funciona sin conexion |
| 📷 | **Camara nativa** | Foto de perfil con `ActivityResultContracts.TakePicture` + `FileProvider` |
| 🌐 | **API REST (Spring Boot)** | Retrofit + Gson contra la API del proyecto (`/api/hitos`, `/api/faq`, `/api/entregables`) con Room como cache offline-first |
| 🔔 | **Notificaciones locales** | Recordatorios programados con `AlarmManager` un dia antes de la fecha limite (permiso `POST_NOTIFICATIONS` en tiempo de ejecucion) |
| 🎞️ | **Animaciones** | Transiciones entre pantallas, AnimatedVisibility, barra de progreso animada, colores por estado, escala al presionar tarjetas, contenido expandible en FAQ |

## 🛠️ Stack tecnologico

| Capa | Tecnologia | Version | Para que sirve |
|---|---|---|---|
| **Lenguaje** | Kotlin | 2.2.10 | Lenguaje principal de la app |
| **UI** | Jetpack Compose | BOM 2026.02.01 | UI declarativa 100% nativa |
| **UI** | Material 3 | via BOM | Sistema de diseno, tema dinamico claro/oscuro |
| **Navegacion** | Navigation Compose | 2.9.8 | Grafos de navegacion y argumentos tipados |
| **Arquitectura** | ViewModel + StateFlow | 2.9.4 | Gestion reactiva del estado (MVVM) |
| **Persistencia** | Room (SQLite) | 2.8.5 | Base de datos relacional local (entregables, usuarios) |
| **Persistencia** | DataStore Preferences | 1.3.0 | Perfil, ajustes y sesion persistida |
| **Red** | Retrofit + Gson | 3.0.0 / 2.13.1 | Consumo de la API REST Spring Boot |
| **Build** | AGP + Gradle + KSP | 9.4.1 / 9.6.0 / 2.0.2 | Compilacion, wrapper y procesamiento de Room |
| **Testing** | JUnit 4 | 4.13.2 | 38 pruebas unitarias de validacion y autenticacion |

## 🏛️ Arquitectura (MVVM)

```mermaid
flowchart TB
    subgraph UI["ui/ — Jetpack Compose"]
        Screens["Pantallas (Screens)"]
        VM["ViewModels + StateFlow"]
    end
    subgraph Domain["domain/ — logica pura"]
        Models["Modelos de dominio"]
        Valid["Validadores testeados"]
    end
    subgraph Data["data/ — persistencia"]
        Repo["Repositorios"]
        Room[("tutor_esucar.db")]
        DS[("perfil_ajustes")]
    end
    Screens --> VM
    VM --> Valid
    VM --> Repo
    VM --> Models
    Repo --> Room
    Repo --> DS
```

La UI **nunca** contiene reglas de negocio: solo muestra los mensajes que producen los
validadores del dominio, y accede a datos a traves de repositorios.

## 📁 Estructura del proyecto

```
app/src/main/java/cl/esucar/tutor/
├── TutorApp.kt                  Application + ServiceLocator
├── MainActivity.kt              Actividad unica (tema + navegacion)
├── domain/
│   ├── model/                   Modelos de dominio (Entregable, Etapa, Faq, Perfil)
│   └── validation/              Validaciones centralizadas (sin dependencias de UI)
├── data/
│   ├── local/                   Room: entidad, DAO y base de datos
│   ├── datastore/               DataStore: perfil y preferencias
│   ├── repository/              Repositorios (Entregable, Guia, FAQ, Usuario)
│   └── remote/                  Retrofit: TutorApi, DTOs y cliente HTTP
├── notifications/               Notificaciones locales (canal, scheduler, receiver)
├── navigation/                  Rutas y NavHost con transiciones
└── ui/
    ├── theme/                   Tema Material 3
    ├── components/              Componentes reutilizables (campos validados, chips, progreso)
    ├── home/                    Inicio con progreso y accesos rapidos
    ├── guia/                    Guia metodologica y detalle de etapas
    ├── faq/                     Buscador de preguntas frecuentes
    ├── entregables/             Lista y formulario validado de entregables
    ├── perfil/                  Perfil, camara y ajustes
    └── auth/                    Login y registro institucional
```

## 🚀 Como ejecutar

1. Abrir el proyecto en **Android Studio** (File > Open > carpeta del repositorio).
2. Esperar la sincronizacion de Gradle (descarga automatica de dependencias).
3. Seleccionar un emulador (**API 24 o superior**) o dispositivo fisico con depuracion USB.
4. Ejecutar el boton **Run** (Shift + F10).

> **Requisitos:** Android Studio con JDK 17+, Android SDK 37, Gradle 9.6 (wrapper incluido).

### 🔑 Acceso de prueba

La app es institucional (ESUCAR): primero se debe iniciar sesion o registrarse con el perfil
correspondiente. Para pruebas existe la cuenta de demostracion:

| Campo | Valor |
|---|---|
| Correo | `demo@esucar.cl` |
| Contrasena | `demo1234` |

(Boton *"Ingresar con cuenta de demostracion"* en la pantalla de login). La sesion persiste en
el dispositivo y se cierra desde **Perfil > Cerrar sesion**.

## 💾 Persistencia local

- **Room** (`tutor_esucar.db`):
  - `entregables` — titulo, etapa, descripcion, fecha limite, estado *(Por iniciar / En desarrollo / Enviado / Aprobado)* y recordatorio.
  - `usuarios` — nombre, correo unico, hash de contrasena (SHA-256 + salt) y rol.
- **Room** — cache de contenidos: `hitos` y `faq` (sincronizados desde la API y disponibles sin conexion).
- **DataStore** (`perfil_ajustes`): nombre, correo, carrera, semestre, ruta de la foto, modo oscuro y preferencia de notificaciones.

## 🌐 API REST (backend Spring Boot)

La app consume la API REST del proyecto: backend **Spring Boot 3.4 + H2** (Java 17),
incluido en este repositorio en la carpeta **`backend/`**. La sincronizacion alimenta la cache Room.

| Metodo | Ruta | Uso en la app |
|---|---|---|
| GET | `/api/hitos` | Boton **"Actualizar desde el servidor"** en la Guia |
| GET | `/api/faq` | Banco de preguntas (se cachea con la guia) |
| GET | `/api/entregables` | Entregables registrados en el servidor |
| POST | `/api/entregables` | Accion **"Enviar al profesor"** en Mis entregables |

**Arrancar el backend:** `cd backend` y `./gradlew bootRun` (puerto 8080). Requiere JDK 17
(Android Studio trae uno propio; en Windows puede usarse `C:\Program Files\Java\jdk-17`).

| Dispositivo | URL |
|---|---|
| Emulador | `http://10.0.2.2:8080/` (por defecto, `BuildConfig.API_URL`) |
| Telefono fisico | `./gradlew assembleDebug -PapiUrl=http://IP-DE-TU-PC:8080/` (misma red WiFi) |

**Modo offline:** las pantallas leen siempre de Room; sin red la app funciona con los datos
ya sincronizados y muestra el error con opcion de reintentar.

## 🧪 Pruebas

`./gradlew test` — **38 pruebas JUnit, todas en verde** ✅

| Suite | Cobertura |
|---|---|
| `ValidadoresTest` (25) | Campos requeridos, email institucional, contrasena segura, nombre completo, semestre, fechas y formularios completos |
| `AuthValidacionTest` (12) | Login y registro: correos invalidos, contrasenas inseguras, confirmacion, perfiles |

## 👥 Equipo

<div align="center">

**Rodrigo Godoy** · **Axel Brogi**

*Asignatura:* DSY1105 — Desarrollo de Aplicaciones Moviles_002V (Duoc UC)
*Profesor:* Juan Guillermo Azocar Malverde

</div>
