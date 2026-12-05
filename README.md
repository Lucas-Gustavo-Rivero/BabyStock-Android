
<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-100%25-B125EA?style=for-the-badge&logo=kotlin" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-Ui-4285F4?style=for-the-badge&logo=android" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Room-Database-34A853?style=for-the-badge&logo=sqlite" alt="Room" />
  <img src="https://img.shields.io/badge/Koin-DI-FF7800?style=for-the-badge" alt="Koin" />
  <img src="https://img.shields.io/badge/Architecture-MVVM-00C4B6?style=for-the-badge" alt="MVVM" />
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
  <img width="15%"  alt="Productos" src="https://github.com/user-attachments/assets/417983fa-fcab-463b-9f8f-64a5233543fa" />
  <img width="15%"  alt="ProductosBuscar" src="https://github.com/user-attachments/assets/d1185b07-ee4b-4f5d-8a54-b8fecdcf931f" />
  <img width="15%"  alt="DetalleProducto" src="https://github.com/user-attachments/assets/80b5301f-bc59-4567-9c81-5078dd6f4a0f" />
  <img width="15%"  alt="DetalleProducto2" src="https://github.com/user-attachments/assets/165dca46-3c33-46af-a28c-5d2d6638703e" />
  <img width="15%"  alt="EditarProducto" src="https://github.com/user-attachments/assets/5d41ff3a-8b94-4802-9b98-b8dceaf5da36" />
  <img width="15%"  alt="EditarProducto2" src="https://github.com/user-attachments/assets/44fd35c9-d6fe-4c2b-862e-6f3bbacb93f2" />
  <img width="15%" alt="EliminarProductp" src="https://github.com/user-attachments/assets/edceeb54-5e0e-4b5d-8915-32000fd90e8d" />

</p>

###  Categorías y Organización
<p align="center">
  <img width="10%" alt="Categorias" src="https://github.com/user-attachments/assets/7c13e848-b8c2-4360-a65f-fbd76603f3be" />
  <img width="10%" alt="DetalleCategoria" src="https://github.com/user-attachments/assets/c2895fdf-efb2-484c-9566-3e0a86e172b1" />
  <img width="10%" alt="DetalleCategoria2" src="https://github.com/user-attachments/assets/a33efbef-e6c4-45ff-98a1-a5fd993cbe75" />
  <img width="10%" alt="CrearCategoria" src="https://github.com/user-attachments/assets/05cfc1da-884b-44b4-8297-db0f276f0cb1" />
  <img width="10%" alt="CrearCategoria2" src="https://github.com/user-attachments/assets/daa3e66a-1e13-42a0-9f87-7f3fa5fbbdec" />
  <img width="10%" alt="CrearCategoria3" src="https://github.com/user-attachments/assets/51078d99-de4a-4b06-9824-75493a8fabb7" />
  <img width="10%" alt="EditarCategoria" src="https://github.com/user-attachments/assets/625fa046-9775-4889-ac94-7a081d1a666c" />
  <img width="10%" alt="EditarCategoria2" src="https://github.com/user-attachments/assets/ee12c042-96a1-49dc-b2ba-380c2783412a" />
</p>

##  Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/BabyStock.git
