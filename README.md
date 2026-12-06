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
![Version](https://img.shields.io/badge/version-2.0%20%C2%B7%20API%20REST-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-6DB33F?logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![H2](https://img.shields.io/badge/H2-Database-0B5FA5)
![Retrofit](https://img.shields.io/badge/Retrofit-3.0.0-48B983?logo=square&logoColor=white)
![Duoc UC](https://img.shields.io/badge/Duoc%20UC-DSY1105-1A2B5C)

</div>

---

## 🧩 El problema que resuelve

Los estudiantes de **Trabajo de Titulo I, II y III** carecen de una herramienta movil que les
permita consultar la guia metodologica, resolver dudas de formato y citacion, y llevar el
control de sus entregas fuera del aula. Esta app funciona como **tutor virtual** que guia paso
a paso el proceso y reduce las consultas repetitivas a los profesores guia.

## 🆕 Novedades de la versión 2 — integración con backend

Esta versión conecta la app con su **API REST propia en Spring Boot** (el profe pidió que la
versión anterior consuma el backend). Todo lo anterior sigue funcionando igual.

| # | Se agrego | Detalle |
|---|---|---|
| 1 | **Backend Spring Boot** (`backend/`) | API REST con Java 17 + Spring Boot 3.4 + H2 en memoria. 6 hitos, 12 FAQ y entregables con datos semilla |
| 2 | **Endpoints REST** | `GET /api/hitos`, `GET /api/hitos/{id}`, `GET /api/faq?categoria=`, `GET /api/entregables`, `POST /api/entregables` |
| 3 | **Retrofit + Gson** | Cliente HTTP unico (`RetrofitClient`), contrato `TutorApi`, DTOs y mapeo al dominio |
| 4 | **Room v3 (cache)** | Tablas `hitos` y `faq` como cache local + migracion 2→3 que conserva los datos existentes |
| 5 | **Sincronizacion de contenidos** | Boton **"Actualizar desde el servidor"** en la Guia con estados: cargando / exito / error |
| 6 | **Enviar al profesor** | Accion POST por entregable: queda marcado **"Enviado al profesor"** (o error y reintentar) |
| 7 | **Offline-first** | Las pantallas leen siempre de Room: sin red la app funciona igual con los datos ya sincronizados |
| 8 | **URL configurable** | Emulador `127.0.0.1:8080` con `adb reverse`; telefono fisico con `-PapiUrl=http://IP-PC:8080/` |
| 9 | **Manejo de errores de red** | Se distingue HTTP (el servidor respondio con error) de IOException (no hubo conexion) con mensajes claros |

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
| **Backend** | Spring Boot (Web + Data JPA + Validation) | 3.4.5 | API REST del proyecto y persistencia |
| **Backend** | H2 (en memoria) | 2.3.232 | Base de datos con datos semilla (`data.sql`) |
| **Backend** | Java + Gradle | 17 / 8.14 | Lenguaje y build del backend (carpeta `backend/`) |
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
    subgraph Data["data/ — datos"]
        Repo["Repositorios"]
        Room[("Room · tutor_esucar.db<br/>entregables · usuarios<br/>hitos · faq (cache)")]
        DS[("DataStore · perfil_ajustes")]
        Remote["remote/ · Retrofit<br/>TutorApi + DTOs"]
    end
    subgraph Backend["backend/ — Spring Boot 3.4 (Java 17)"]
        REST["API REST<br/>/api/hitos · /api/faq · /api/entregables"]
        H2[("H2 en memoria<br/>+ data.sql")]
    end
    Screens --> VM
    VM --> Valid
    VM --> Repo
    VM --> Models
    Repo --> Room
    Repo --> DS
    Repo --> Remote
    Remote -->|"HTTP · JSON"| REST
    REST --> H2
```

### 🔄 Recorrido de una solicitud (ej: sincronizar la guia)

```mermaid
sequenceDiagram
    participant U as Usuario
    participant C as Compose
    participant VM as GuiaViewModel
    participant R as GuiaRepository
    participant T as Retrofit
    participant A as Spring Boot

    U->>C: Pulsa "Actualizar desde el servidor"
    C->>VM: sincronizar()
    VM-->>C: sincronizando = true
    VM->>R: sincronizar()
    R->>T: GET api/hitos
    T->>A: HTTP GET /api/hitos
    A-->>T: 200 OK (JSON con 6 hitos)
    T-->>R: List<HitoDto>
    R->>R: guarda en Room (cache)
    R-->>VM: ResultadoSync.Exito(6)
    VM-->>C: mensaje "6 hitos actualizados"
    C-->>U: lista actualizada + mensaje

    Note over T,A: Si no hay red: IOException → "No se pudo conectar.<br/>Revisa tu conexion e intenta nuevamente."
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

```
backend/                        API REST (Spring Boot 3.4 + H2 · Java 17)
├── build.gradle.kts / settings.gradle.kts
└── src/main/java/cl/esucar/api/
    ├── TutorApiApplication.java
    ├── model/                  Hito · PreguntaFaq · Entregable
    ├── repository/             Repositorios JPA
    └── web/                    Controladores REST + errores JSON uniformes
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
| Emulador | `http://127.0.0.1:8080/` con `adb reverse tcp:8080 tcp:8080` (por defecto) |
| Telefono fisico | `./gradlew assembleDebug -PapiUrl=http://IP-DE-TU-PC:8080/` (misma red WiFi) |

**Emuladores API 36+ (Android 16/17):** estas imagenes bloquean las conexiones de la app a
`10.0.2.2` (red local), aunque el backend este arriba. Solucion:

```bash
adb reverse tcp:8080 tcp:8080   # una vez por sesion de emulador
```

Con eso la app (URL por defecto `127.0.0.1:8080`) funciona directo al pulsar Run en Android Studio.

El `adb reverse` redirige el loopback del emulador a la PC; se pierde al reiniciar el emulador,
asi que hay que repetirlo antes de cada sesion de pruebas.

**Modo offline:** las pantallas leen siempre de Room; sin red la app funciona con los datos
ya sincronizados y muestra el error con opcion de reintentar.

## 📦 APK firmado (release)

```bash
./gradlew assembleRelease
```

Genera `app/build/outputs/apk/release/app-release.apk` firmado con el keystore local
(`keystore.properties` + `keystore/tutor-esucar.jks`, ambos **fuera del repositorio**).
Sin ese archivo el proyecto sigue compilando en debug normalmente.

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
