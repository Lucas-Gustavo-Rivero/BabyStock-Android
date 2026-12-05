
<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-100%25-B125EA?style=for-the-badge&logo=kotlin" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-Ui-4285F4?style=for-the-badge&logo=android" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Room-Database-34A853?style=for-the-badge&logo=sqlite" alt="Room" />
  <img src="https://img.shields.io/badge/Koin-DI-FF7800?style=for-the-badge" alt="Koin" />
  <img src="https://img.shields.io/badge/Architecture-MVVM-00C4B6?style=for-the-badge" alt="MVVM" />
</p><img width="540" height="1204" alt="Productos" src="https://github.com/user-attachments/assets/51a7e80e-4c9e-4d42-87ed-b6eb688646ff" />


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
  <img width="19%"  alt="Productos" src="https://github.com/user-attachments/assets/417983fa-fcab-463b-9f8f-64a5233543fa" />
  <img width="19%"  alt="ProductosBuscar" src="https://github.com/user-attachments/assets/d1185b07-ee4b-4f5d-8a54-b8fecdcf931f" />
  <img width="19%"  alt="DetalleProducto" src="https://github.com/user-attachments/assets/80b5301f-bc59-4567-9c81-5078dd6f4a0f" />
  <img width="19%"  alt="DetalleProducto2" src="https://github.com/user-attachments/assets/165dca46-3c33-46af-a28c-5d2d6638703e" />
  <img width="19%"  alt="EditarProducto" src="https://github.com/user-attachments/assets/5d41ff3a-8b94-4802-9b98-b8dceaf5da36" />
  <img width="19%"  alt="EditarProducto2" src="https://github.com/user-attachments/assets/44fd35c9-d6fe-4c2b-862e-6f3bbacb93f2" />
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
