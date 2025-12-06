-----Descripción del Proyecto y Temática Elegida:------

El proyecto "Gestión de Pilotos y Carreras" es una aplicación web desarrollada con Spring Boot y Thymeleaf que permite gestionar la información de pilotos y sus respectivas carreras. El sistema permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre los datos de los pilotos, con un enfoque en almacenar y visualizar sus detalles como nombre, apellido y edad. Además, los usuarios pueden gestionar las carreras en las que los pilotos han participado, con la posibilidad de asociar múltiples carreras a cada piloto.

El propósito de este proyecto es proporcionar una plataforma de administración para equipos de carreras, donde los administradores puedan registrar y modificar información relevante sobre los pilotos y sus carreras, visualizando detalles de cada piloto y sus participaciones en eventos deportivos.


-----Listado de Funcionalidades Implementadas------

Gestión de Pilotos:

Ver Listado de Pilotos: Se puede visualizar un listado completo de los pilotos registrados.

Crear Nuevo Piloto: Se puede agregar un nuevo piloto proporcionando su nombre, apellido y edad.

Editar Piloto: Los administradores pueden editar los datos de un piloto ya registrado.

Eliminar Piloto: Se puede eliminar un piloto del sistema.

Ver Detalles de Piloto: Los detalles completos de un piloto, como su nombre, apellido y edad, son accesibles a través de una vista detallada.

Interfaz de Usuario:

Página de Inicio: Una página principal que proporciona enlaces al listado de pilotos y otras funcionalidades.

Formulario de Creación y Edición: Formularios para agregar y editar la información de los pilotos.

Confirmación de Eliminación: Una vista que confirma la eliminación de un piloto antes de realizar la acción.

Base de Datos:

Persistencia de Datos: La información de los pilotos se guarda y se recupera de una base de datos MySQL utilizando JPA.

Actualización Automática del Esquema: Gracias a la configuración de Hibernate, el esquema de la base de datos se actualiza automáticamente según las entidades definidas en el modelo de datos.

-----Instrucciones de Instalación y Ejecución-----

A continuación, se detallan los pasos para instalar y ejecutar el proyecto en tu máquina local.

Requisitos Previos:

- Java JDK 17 o superior debe estar instalado en el sistema.

- Maven debe estar instalado para compilar el proyecto y gestionar sus dependencias.

- Base de Datos MySQL:

