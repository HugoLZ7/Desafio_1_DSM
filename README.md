# Desafío Práctico 1 – "Mi Perfil" (DSM441)

Aplicación Android desarrollada en **Kotlin** que simula un formulario de registro de perfil
personal con 3 pantallas (Activities): Bienvenida, Registro de Perfil (con solicitud de permiso
de cámara) y Perfil Guardado.

## Estructura del repositorio

```
Desafio_1_DSM/
└── MiPerfil/     <-- Este es el proyecto de Android Studio
    ├── app/
    ├── build.gradle.kts
    ├── settings.gradle.kts
    └── ...
```

> ⚠️ **Importante:** el proyecto de Android Studio está dentro de la carpeta **`MiPerfil`**, no en
> la raíz del repositorio. Si al clonar abres la carpeta raíz (`Desafio_1_DSM`), Android Studio no
> reconocerá el proyecto y te mostrará la pantalla de bienvenida vacía (sin nada para editar).

## Cómo clonar y ejecutar el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/HugoLZ7/Desafio_1_DSM.git
   ```
2. Abre **Android Studio**.
3. En la pantalla de bienvenida, selecciona **Open** (no "New Project").
4. Navega dentro de la carpeta clonada y selecciona la subcarpeta **`MiPerfil`** (no la carpeta
   raíz del repositorio) → clic en **Open**.
5. Espera a que Gradle sincronice el proyecto (puede tardar unos minutos la primera vez, ya que
   descarga dependencias).
6. Configura o inicia un emulador desde **Device Manager** (o conecta un dispositivo físico).
7. Ejecuta la app con **Run ▶ 'app'**.

## Requisitos

- Android Studio (versión reciente, con Kotlin DSL soportado).
- SDK mínimo: API 24 (Android 7.0 "Nougat").
- JDK incluido con Android Studio (no requiere instalación adicional).

## Funcionalidad principal

- **MainActivity:** pantalla de bienvenida con botón "Iniciar".
- **RegistroActivity:** formulario de perfil (nombres, correo, teléfono, fecha de nacimiento,
  dirección) con validaciones por campo y solicitud del permiso de cámara en tiempo de ejecución.
- **PerfilActivity:** muestra el resumen del perfil guardado, con opciones para volver al inicio o
  registrar un nuevo perfil.

## Autor

Hugo López Rivera — Universidad Don Bosco, DSM441, Ciclo 02-2026.
