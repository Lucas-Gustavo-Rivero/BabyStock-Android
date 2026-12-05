# BabyStock - Android Inventory Management App

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-100%25-B125EA?style=for-the-badge&logo=kotlin" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-Ui-4285F4?style=for-the-badge&logo=android" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Room-Database-34A853?style=for-the-badge&logo=sqlite" alt="Room" />
  <img src="https://img.shields.io/badge/Koin-DI-FF7800?style=for-the-badge" alt="Koin" />
  <img src="https://img.shields.io/badge/Architecture-MVVM-00C4B6?style=for-the-badge" alt="MVVM" />
</p>

<!-- Acá podés poner una imagen ancha horizontal que sea la "portada" de tu proyecto, o dejar solo las capturas de abajo -->
<p align="center">
  <img src="[URL_IMAGEN_DE_PORTADA_O_CAPTURA_PRINCIPAL]" width="100%" alt="BabyStock Cover" />
</p>

##  Sobre el Proyecto

**BabyStock** es una aplicación nativa para Android diseñada para ayudar a los padres a gestionar de manera eficiente el inventario de productos de sus bebés (pañales, higiene, alimentación, etc.). 

El proyecto fue desarrollado como una demostración práctica del **Modern Android Development (MAD)**. Se priorizó una arquitectura limpia y escalable, código reactivo y una interfaz de usuario (UX/UI) fluida, moderna y amigable, utilizando paletas de colores pastel y componentes personalizados.

##  Funcionalidades Principales

- **Gestión de Inventario (CRUD):** Creación, lectura, actualización y eliminación de productos y categorías.
- **Alertas de Stock Inteligentes:** Seguimiento de stock mínimo por producto con indicadores visuales reactivos en la interfaz.
- **Buscador en Tiempo Real:** Filtrado de productos mediante búsquedas optimizadas con StateFlow.
- **Diseño Dinámico (UI):** Las tarjetas de los productos heredan y adaptan dinámicamente los colores y la iconografía de su categoría padre.
- **Relaciones Complejas de Datos:** Consultas SQL avanzadas en Room con Joins y uso de `@Embedded` y `@Relation` para relaciones One-to-Many.

##  Stack Tecnológico

El proyecto está construido 100% en **Kotlin** utilizando las librerías oficiales recomendadas por Google para el desarrollo moderno en Android:

*   **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material Design 3, animaciones, layouts adaptativos, edge-to-edge).
*   **Arquitectura:** MVVM (Model-View-ViewModel) + Clean Architecture por capas (Data, Domain, UI).
*   **Inyección de Dependencias:** [Koin](https://insert-koin.io/) (Módulos separados para Repositorios, ViewModels y Room).
*   **Base de Datos Local:** [Room Database](https://developer.android.com/training/data-storage/room) con Coroutines y Kotlin Flow.
*   **Asincronismo y Reactividad:** Kotlin Coroutines & `StateFlow` / `SharedFlow` para manejar el estado de la UI (UDF - Unidirectional Data Flow).
*   **Navegación:** Type-safe Navigation (Androidx Navigation 3).
*   **Build System:** Gradle Kotlin DSL (con `libs.versions.toml` para gestión centralizada de dependencias).

## Estructura del Proyecto

El código está organizado siguiendo principios de separación de responsabilidades (Separation of Concerns):

*   `di/`: Configuración de Inyección de Dependencias (Koin).
*   `data/`: Acceso a datos. Contiene los DAOs, Entidades de Room, TypeConverters y la implementación de los Repositorios.
*   `domain/`: Modelos de negocio puros y funciones de mapeo (Data <-> Domain).
*   `ui/`: Capa de presentación. Subdividida por features (`producto/`, `categoria/`). Cada feature contiene sus Screens (Compose), ViewModels y estados (`UiState`).
*   `ui/theme/`: Configuración del sistema de diseño (Tipografías, Colores, Tema).

## Capturas de Pantalla

###  Productos e Inventario
<p align="center">
  <img src="https://github.com/user-attachments/assets/b248a39f-a2e6-42bc-9d7e-7cbf9b14f6b1" width="24%" alt="Lista de Productos" />
  <img src="https://github.com/user-attachments/assets/d193d56a-1d54-4a4b-871d-55e10cb233d3" width="24%" alt="Búsqueda de Productos" />
  <img src="https://github.com/user-attachments/assets/c5f3e4e9-11c5-4b1f-bc87-ce5733f1ab1f" width="24%" alt="Detalle de Producto" />
  <img src="https://github.com/user-attachments/assets/5c338bd7-7f8e-496a-b286-63e8a4a58b68" width="24%" alt="Edición de Producto" />
</p>

###  Categorías y Organización
<p align="center">
  <img src="https://github.com/user-attachments/assets/0b9d52eb-de09-4df1-863a-23d9426f076c" width="24%" alt="Lista de Categorías" />
  <img src="https://github.com/user-attachments/assets/68170e97-ec4b-4b2a-874e-536bc9c5123d" width="24%" alt="Detalle de Categoría (Higiene)" />
  <img src="https://github.com/user-attachments/assets/107127e2-474c-473d-8ddf-537446bb354c" width="24%" alt="Detalle de Categoría (Pañales)" />
  <img src="https://github.com/user-attachments/assets/26f06a9d-b4f0-410a-8bf8-23c8a9f606e1" width="24%" alt="Alerta de Eliminación" />
</p>

###  Formularios y Creación
<p align="center">
  <img src="https://github.com/user-attachments/assets/f764a7cd-fecb-4395-8854-bc7f83b6f2ef" width="24%" alt="Crear Producto" />
  <img src="https://github.com/user-attachments/assets/3855ffbc-8c3b-4835-be02-e2eb8decf6fc" width="24%" alt="Crear Categoría (Vacío)" />
  <img src="https://github.com/user-attachments/assets/95ed7c15-fc2c-4b5b-8664-5390772f778d" width="24%" alt="Crear Categoría (Lleno)" />
  <img src="https://github.com/user-attachments/assets/032997d9-482a-4363-8f0a-6e5cd9630c72" width="24%" alt="Modificar Categoría" />
</p>

##  Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/BabyStock.git
