** Aplicación GPS_360 2.0

### Descripción

La versión 2.0 de GPS 360 representa una evolución significativa de la aplicación al integrar todos los módulos principales necesarios para el registro, almacenamiento, visualización y administración de trayectos GPS. Esta actualización incorpora una interfaz gráfica renovada, un sistema de autenticación conectado a base de datos, captura de recorridos en tiempo real mediante GPS, visualización de trayectos en listas y mapas interactivos, además de herramientas de gestión para modificar la información almacenada.
La aplicación fue desarrollada en Android Studio utilizando Java, implementando servicios web para la comunicación con una base de datos remota. Gracias a esta integración, los usuarios pueden capturar recorridos, almacenarlos de forma segura, visualizarlos posteriormente en diferentes formatos y administrarlos desde una única plataforma.


## Ana Valeria Marquez Lucero: Modulo de Inicio de Sesión

Se implementó el módulo de inicio de sesion y menu principal de la aplicación GPS 360 en Android Studio utilizando Java y realizando una conexion a la base de datos para lograr el inicio de sesion de igual forma se le atribuye la interfaz grafica de la aplicacion.

### Funcionalidades implementadas
- Pantalla de bienvenida.
- Navegación hacia menú principal.
- Menú principal con acceso a módulos.
- Diseño personalizado.
- Paleta de colores institucional.
- Integración de logo de la aplicación.
- Configuración de tema visual.
- Conexion con base de datos

## Penelope Monserrat Cruz Juarez: Módulo de Captura de Trayectos

Se implementó el módulo de captura de trayectos de la aplicación GPS 360 en Android Studio utilizando Java.

### Funcionalidades implementadas

- Integración del botón Capturar dentro del menú principal.
- Creación de la actividad CapturaTrayectoActivity.
- Captura de ubicación mediante GPS.
- Solicitud de permisos de ubicación.
- Cronómetro para registrar el tiempo del recorrido.
- Cálculo de distancia recorrida.
- Conteo de puntos GPS capturados.
- Registro del nombre del trayecto.
- Botones para iniciar, pausar, reanudar y guardar la captura.
- Conexión con servicios web alojados en Hostinger.
- Preparación para el almacenamiento de coordenadas en la base de datos.

 ## Cristobal Sermas Silva: Modulo de Lista de Trayectos

Se implementó el módulo de lista de trayectos de la aplicación GPS 360 en Android Studio utilizando Java y realizando una conexion a la base de datos para lograr visualizar el contenido guardado ( en este caso los trayectos generados).

### Funcionalidades implementadas

- Visualización de todos los trayectos almacenados en la base de datos.
- Obtención de información mediante servicios web conectados a la base de datos MySQL.
- Actualización automática de la lista al acceder al módulo.
- Presentación organizada de los trayectos registrados por el usuario.
- Consulta de datos relevantes de cada trayecto, como nombre e información asociada.
- Conexión remota con el servidor de alojamiento para recuperar los registros guardados.
- Interfaz intuitiva que facilita la navegación y selección de trayectos.
- Gestión eficiente de la información almacenada para mejorar la experiencia del usuario.
- Integración con el sistema general de la aplicación GPS 360.
- Compatibilidad con dispositivos Android desarrollados en Android Studio utilizando Java.

## David Romero Tochihuilt: Modulo de Mapa

Se implementó el módulo de visualización de trayectos en mapa de la aplicación GPS 360 utilizando Android Studio y lenguaje Java. Este módulo permite representar gráficamente los recorridos almacenados en la base de datos, mostrando la ruta seguida por el usuario mediante un trazado sobre el mapa, así como información relevante relacionada con el trayecto.

### Funcionalidades implementadas

- Visualización gráfica de los trayectos registrados sobre el mapa.
- Representación de la ruta mediante líneas de color personalizadas para mejorar la identificación     del recorrido.
- Uso de marcadores personalizados para señalar el punto de inicio y el punto final del trayecto.
- Cálculo automático de la distancia total recorrida.
- Cálculo y visualización de la duración total del trayecto.
- Presentación de información resumida del recorrido directamente en la interfaz del mapa.
- Botón flotante para centrar automáticamente la vista en la ubicación de la ruta.
- Reencuadre automático del mapa para mostrar el recorrido completo dentro de la pantalla.
- Integración con los datos almacenados en la base de datos para recuperar las coordenadas del         trayecto seleccionado.
- Interfaz intuitiva que facilita la consulta y análisis visual de los recorridos realizados.

## Daniel Perez Rios: Modulo Gestión
 
Se implementó el módulo de gestión de trayectos de la aplicación GPS 360 utilizando Android Studio y lenguaje Java. Este módulo permite administrar los trayectos previamente almacenados por el usuario, proporcionando funcionalidades para modificar y eliminar registros de forma segura mediante la comunicación con servicios web conectados a la base de datos.


### Funciones implementadas

- Visualización de los trayectos registrados por el usuario.
- Renombrado de trayectos almacenados en la base de datos.
- Eliminación de trayectos existentes.
- Actualización de la información mostrada después de realizar cambios.
- Comunicación con servicios web para ejecutar operaciones sobre la base de datos.
- Validación de datos antes de realizar modificaciones.
- Sincronización entre la aplicación móvil y el servidor.
- Gestión eficiente de registros para mantener actualizada la información del usuario.
- Integración con el módulo de lista de trayectos.
- Interfaz sencilla e intuitiva para la administración de recorridos.

## Lista de mejoras

- Incorporación de una pantalla de bienvenida y menú principal funcional.
- Diseño visual renovado con identidad gráfica propia de la aplicación GPS 360.
- Integración de logo, colores y tema visual personalizado.
- Desarrollo completo del módulo de captura de trayectos.
- Captura de ubicaciones GPS en tiempo real.
- Registro automático de coordenadas durante el recorrido.
- Cronómetro integrado para medir la duración del trayecto.
- Cálculo de distancia recorrida durante la captura.
- Incorporación de controles para iniciar, pausar, reanudar y guardar recorridos.
- Interfaz optimizada para la navegación entre recorridos.
- Inclusión de funciones de búsqueda de trayectos.
- Organización y filtrado de información para facilitar las consultas.
- Cálculo y visualización de la duración total del trayecto.
- Implementación de botón flotante para centrar la ruta en el mapa.
- Reencuadre automático para visualizar el recorrido completo.
- Integración del módulo de gestión de trayectos.
- Funcionalidad para renombrar trayectos existentes.
- Actualización inmediata de la información después de realizar cambios.
- Mejoras en la organización y administración de los datos del usuario.
- Integración completa entre los módulos de captura, lista, mapa y gestión.
- Experiencia de usuario más intuitiva y eficiente para el seguimiento de recorridos GPS.

## Imagenes
## Inicio de sesion 
<img width="1080" height="2412" alt="imagen" src="https://github.com/user-attachments/assets/d896f029-1b53-4512-b1a3-91d2815f43fb" />

## Capturar trayecto
<img width="1080" height="2412" alt="imagen" src="https://github.com/user-attachments/assets/5b6fdcf3-00ce-4fcc-a924-9e42936a5c59" />

## Lista de trayectos
<img width="716" height="1600" alt="imagen" src="https://github.com/user-attachments/assets/908ea0be-242c-4d6f-92dd-81f4abfc3f80" />

<img width="716" height="1600" alt="imagen" src="https://github.com/user-attachments/assets/f4ed49da-c959-43fe-9bbb-a96184e4b88a" />

## Gestion
<img width="258" height="466" alt="imagen" src="https://github.com/user-attachments/assets/a472d691-3f66-4fd4-bbdf-8222ebef1b9c" />

<img width="255" height="463" alt="imagen" src="https://github.com/user-attachments/assets/fad2bbf6-4824-437c-94b8-1788fc329c89" />

<img width="716" height="1600" alt="imagen" src="https://github.com/user-attachments/assets/317ec228-7d05-4100-91d5-c1a81f1262fe" />

<img width="716" height="1600" alt="imagen" src="https://github.com/user-attachments/assets/39cac8e3-cc46-4ed0-a01c-7c2cb0f0259e" />

<img width="716" height="1600" alt="imagen" src="https://github.com/user-attachments/assets/57a9e197-9d85-4d32-860a-4b7ebafa2e6b" />

## Mapa
<img width="288" height="598" alt="imagen" src="https://github.com/user-attachments/assets/88e779b6-6cf6-44f3-ac74-8a2e5befa7a9" />















