# Sistema de Gestión para Marisquería

Aplicación de escritorio desarrollada en Java para digitalizar y mejorar la administración de inventarios, recepción de productos, tickets y pagos a proveedores dentro de una marisquería.

El sistema permite reemplazar procesos manuales y tickets físicos por un control digital organizado, reduciendo errores de captura, pérdida de información y dificultades para consultar movimientos anteriores.

## Descripción del proyecto

El proyecto fue desarrollado como una solución para gestionar las operaciones internas de una marisquería, principalmente:

* Recepción de productos suministrados por proveedores.
* Registro de tickets de compra.
* Control de pagos de contado y a crédito.
* Consulta de tickets pendientes y pagados.
* Administración del inventario por almacén.
* Registro de movimientos y traspasos de productos.
* Gestión de usuarios, proveedores y productos.
* Generación y exportación de reportes.

La aplicación utiliza una arquitectura **MVC (Modelo–Vista–Controlador)** para separar la interfaz gráfica, la lógica del sistema y el acceso a la base de datos.

---

## Funcionalidades principales

### Inicio de sesión y control de acceso

El sistema cuenta con autenticación de usuarios y diferentes niveles de acceso.

Los principales roles son:

* **Administrador:** gestiona usuarios, proveedores, productos, inventario y pagos.
* **Empleado de inventario:** registra recepciones, genera tickets, consulta existencias y realiza movimientos.
* **Encargado de pagos:** consulta tickets pendientes y registra su liquidación.

### Gestión de inventario

Permite consultar los productos disponibles dentro de los diferentes almacenes.

La información puede filtrarse por:

* Producto.
* Proveedor.
* Almacén.

También es posible exportar los registros del inventario a archivos de Excel.

### Recepción de productos

El módulo de recepción permite:

1. Seleccionar al proveedor.
2. Elegir el tipo de pago: contado o crédito.
3. Seleccionar los productos recibidos.
4. Registrar cantidad y precio unitario.
5. Generar un ticket de recepción.
6. Actualizar automáticamente el inventario.

Cada ticket queda asociado al usuario responsable, al proveedor y a los productos recibidos.

### Control de tickets y pagos

La interfaz de pagos muestra información como:

* Identificador del ticket.
* Fecha de registro.
* Proveedor.
* Total del ticket.
* Estado del pago.

Los tickets pueden encontrarse en estado:

* Pendiente.
* Pagado.

El usuario puede filtrar los resultados por proveedor y estado, ordenar la información desde los encabezados de la tabla y consultar el contenido detallado de cada ticket.

Cuando se realiza el pago de un ticket pendiente, el sistema actualiza su estado a pagado.

### Movimientos entre almacenes

El sistema permite realizar traspasos de productos entre diferentes áreas o almacenes.

Cada movimiento registra:

* Producto.
* Cantidad.
* Almacén de origen.
* Almacén de destino.
* Fecha del movimiento.

También se conserva un historial de traspasos que puede consultarse y exportarse.

### Administración del sistema

Los usuarios con permisos de administrador pueden:

* Registrar, modificar y desactivar usuarios.
* Registrar, modificar y desactivar proveedores.
* Registrar, modificar y desactivar productos.
* Consultar información del inventario.
* Acceder al módulo de pagos.
* Administrar los diferentes catálogos del sistema.



## Tecnologías utilizadas

* Java
* Apache NetBeans
* MySQL
* MySQL Workbench
* JDBC
* Arquitectura MVC
* Procedimientos almacenados
* Programación orientada a objetos


## Arquitectura MVC

El proyecto fue organizado utilizando el patrón Modelo–Vista–Controlador.

### Modelo

Contiene las clases encargadas de:

* Conectarse con MySQL
* Ejecutar consultas
* Ejecutar procedimientos almacenados
* Recuperar información
* Registrar, modificar y eliminar datos


### Vista

Contiene las interfaces gráficas desarrolladas con Java Swing.

Entre las principales vistas se encuentran:

* Inicio de sesión
* Menú del administrador
* Inventario.
* Recepción de productos
* Movimientos
* Traspasos
* Configuración
* Control de pagos
* Detalle de tickets

### Controlador

Conecta las vistas con los modelos y contiene la lógica necesaria para responder a las acciones realizadas por el usuario.


## Base de datos

La base de datos fue diseñada en MySQL Workbench y contiene las entidades necesarias para administrar la operación del sistema.

Entre las tablas principales se encuentran:

* usuarios
* proveedores
* productos
* tickets`

También se implementaron procedimientos almacenados para centralizar operaciones importantes, tales como:

* Mostrar tickets
* Consultar el contenido de un ticket
* Registrar productos
* Registrar proveedores


## Reglas de negocio


## Mi participación en el proyecto

Mi participación se centró principalmente en las siguientes áreas:

### Administración de la base de datos

Participé en el diseño, creación y administración de la base de datos utilizada por el sistema.

Entre mis actividades se encuentran:

* Diseño del modelo relacional
* Creación y administración de tablas
* Definición de claves primarias y foráneas
* Configuración de relaciones entre entidades
* Creación de consultas SQL
* Desarrollo y corrección de procedimientos almacenados
* Implementación de funciones dentro de MySQL


### Desarrollo de interfaces

Colaboré en el diseño y desarrollo de algunas vistas de la aplicación utilizando Java Swing

### Documentación

También participé en la elaboración de la documentación técnica y de usuario del proyecto


Esta participación me permitió fortalecer mis conocimientos en bases de datos, desarrollo de aplicaciones de escritorio, arquitectura MVC, documentación de software y trabajo colaborativo


## Aprendizajes obtenidos

Durante el desarrollo de este proyecto se aplicaron conocimientos relacionados con:

* Programación orientada a objetos
* Desarrollo de interfaces gráficas
* Arquitectura MVC
* Modelado de bases de datos
* Consultas SQL
* Procedimientos almacenados
* Conexión entre Java y MySQL
* Validación de información
* Documentación de software
* Trabajo colaborativo


---

## Estado del proyecto



## Autor y participación

Juan Manuel Lizama Silva

Participación principal:

* Administración de la base de datos.
* Desarrollo y corrección de procedimientos almacenados.
* Integración de Java con MySQL.
* Desarrollo de algunas vistas del sistema.
* Elaboración de manuales y documentación del proyecto.

---

## Proyecto académico

Proyecto desarrollado como parte de la formación en Ingeniería en Tecnologías de la Información, aplicando conocimientos de programación orientada a objetos, bases de datos, desarrollo de interfaces y documentación de sistemas.
