# MY WALLET

**Aplicación móvil Android para la consulta de indicadores históricos de Bitcoin.**

MY WALLET es una aplicación móvil desarrollada como parte de la asignatura **Herramientas de Programación Móvil**. Su propósito es implementar una interfaz de billetera digital enfocada en Bitcoin, incorporando gestión de sesiones de usuario, almacenamiento local de preferencias y consulta de información económica mediante una API externa.

## Características principales

- **SplashScreen:** pantalla inicial con identidad visual propia de MY WALLET.
- **Inicio de sesión:** formulario de acceso mediante nombre de usuario y contraseña.
- **Gestión de sesión:** almacenamiento y recuperación del nombre de usuario y estado de autenticación mediante SharedPreferences.
- **Persistencia:** permite mantener la sesión iniciada al cerrar y volver a abrir la aplicación.
- **Cierre de sesión:** permite finalizar la sesión y regresar al formulario de acceso.
- **Consulta de Bitcoin:** conexión con la API pública de Mindicador.
- **Procesamiento JSON:** extracción de los datos generales del indicador y sus registros históricos.
- **Listado histórico:** presentación de fechas y valores mediante ListView y un adaptador personalizado.
- **Ejecución en segundo plano:** utilización de ExecutorService para realizar las operaciones de red sin bloquear la interfaz.

## Tecnologías utilizadas

| Tecnología | Descripción |
|---|---|
| Kotlin | Lenguaje de programación |
| Android Studio | Entorno de desarrollo |
| XML | Diseño de interfaces gráficas |
| SharedPreferences | Almacenamiento local de preferencias |
| HttpURLConnection | Conexión HTTP con la API |
| ExecutorService | Ejecución de tareas en segundo plano |
| Handler y Looper | Comunicación con el hilo principal |
| JSONObject y JSONArray | Procesamiento de respuestas JSON |
| ListView y BaseAdapter | Presentación de registros históricos |
| Git y GitHub | Control de versiones y respaldo del proyecto |

## API utilizada

Para obtener la información de Bitcoin se utiliza el servicio público de Mindicador:

**Endpoint:** https://mindicador.cl/api/bitcoin

La aplicación realiza una solicitud HTTP GET y procesa la respuesta JSON para recuperar los datos del indicador y su serie histórica.

Los registros obtenidos se presentan en una lista que permite visualizar la fecha y el valor correspondiente a cada registro.

## Estructura principal del proyecto

```text
Javier_Parada_20261213/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/javier_parada_20261213/
│           │       ├── SplashActivity.kt
│           │       ├── LoginActivity.kt
│           │       ├── MainActivity.kt
│           │       ├── BitcoinActivity.kt
│           │       ├── BitcoinApiService.kt
│           │       ├── BitcoinResponse.kt
│           │       └── BitcoinAdapter.kt
│           ├── res/
│           │   ├── layout/
│           │   ├── drawable/
│           │   ├── mipmap/
│           │   └── values/
│           └── AndroidManifest.xml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle/
└── README.md
```

## Requisitos para ejecutar el proyecto

- Android Studio.
- Android SDK configurado.
- Kotlin.
- Emulador Android (AVD) o dispositivo físico.
- Conexión a Internet para consultar la API de Mindicador.

## Instalación y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/jparadha/My_Wallet.git
```

2. Abrir Android Studio.
3. Seleccionar **Open** y elegir la carpeta del proyecto.
4. Esperar a que finalice la sincronización de Gradle.
