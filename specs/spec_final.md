# Módulo: Gestión de personajes

## 1. Contexto y alcance

RPG Manager es un sistema de consola para administrar personajes de un juego de rol. Este módulo resuelve un problema concreto: hoy no existe un lugar único donde el jugador registre sus personajes, vea sus atributos y los mantenga ordenados. El módulo permite crear, consultar, editar y eliminar personajes. Cada personaje pertenece a una de tres clases (Guerrero, Mago o Arquero) y recibe atributos iniciales según su clase.

Todos los personajes viven en el **Registro de personajes**, el conjunto de personajes registrados. El Registro es el responsable de que el nombre sea único, de asignar el identificador y de entregar el listado. Los personajes se guardan en memoria mientras el programa está en ejecución; al cerrarlo se pierden.

La consola es quien presenta información y mensajes al jugador. Los personajes y el Registro devuelven datos o un motivo de rechazo, y no muestran mensajes por sí mismos.

El módulo es autocontenido. Su propio concepto de Personaje tiene solo identificador, nombre, clase, nivel, experiencia, vida, ataque y defensa. Del módulo de misiones solo necesita un dato: si un personaje tiene una misión activa. Ese dato lo informa el actor externo Sistema de misiones (simulado) como un valor sí/no de solo lectura. Este módulo no modela misiones, ni como entidad ni como tabla propia.

Quedan fuera de alcance: las cuentas de jugador y la sesión, el inventario y el equipamiento, el combate, las misiones reales, la ganancia de experiencia y la subida de nivel, el ranking, la persistencia en base de datos y la interfaz gráfica. El game master y el administrador del juego son interesados del proyecto, pero este módulo no define operaciones exclusivas para ellos.

Esta versión corrige la v1 a partir de los defectos D-01 a D-11 de la auditoría de la corrida 1.

## 2. Actores

- **Jugador**: persona que usa la consola para crear, consultar, editar y eliminar los personajes.
- **Sistema de misiones (simulado)**: actor externo que, cuando el sistema se lo pregunta, informa si un personaje tiene misión activa como un valor sí/no. No requiere integración real con otro módulo.

## 3. Requerimientos funcionales

- **RF-01** El jugador puede crear un personaje indicando solo un nombre y una clase (Guerrero, Mago o Arquero). El Registro asigna el identificador y el sistema asigna nivel, experiencia, vida, ataque y defensa según RN-04.
  - Criterio de aceptación: dado un nombre que no está en uso y la clase Guerrero, cuando el jugador crea el personaje, entonces se registra con identificador propio, nivel 1, experiencia 0, vida 120, ataque 14 y defensa 12. Ejemplo con la clase Mago: queda con vida 70, ataque 20 y defensa 4. Ejemplo con la clase Arquero: queda con vida 90, ataque 17 y defensa 7.
  - Criterio de rechazo: si el nombre ya existe, se rechaza por RN-01; si el nombre no cumple el formato, se rechaza por RN-02; si la clase no es Guerrero, Mago ni Arquero, se rechaza por RN-04. En los tres casos no se crea el personaje y se informa el código de la regla.

- **RF-02** El jugador puede editar un personaje existente indicando su identificador y los datos nuevos. El único dato que se acepta cambiar es el nombre.
  - Criterio de aceptación: dado el personaje "Aragorn" y el nuevo nombre "Strider", que no está en uso, cuando el jugador edita el nombre, entonces el personaje queda con el nombre "Strider" y conserva su identificador, clase, nivel, experiencia, vida, ataque y defensa.
  - Criterio de rechazo: si el identificador no existe, se rechaza por RN-06; si el nuevo nombre ya pertenece a otro personaje, se rechaza por RN-01; si no cumple el formato, se rechaza por RN-02; si la solicitud incluye un cambio de clase, nivel, experiencia, vida, ataque o defensa, se rechaza por RN-05. En todos los casos no se modifica ningún dato y se informa el código de la regla.

- **RF-03** El jugador puede consultar los datos de un personaje por su identificador.
  - Criterio de aceptación: dado un personaje existente, cuando el jugador lo consulta, entonces se devuelven identificador, nombre, clase, nivel, experiencia, vida, ataque y defensa.
  - Criterio de rechazo: si el identificador no existe, se rechaza por RN-06 y no se modifica ningún dato.

- **RF-04** El jugador puede listar todos los personajes del Registro, con la opción de filtrar por clase.
  - Criterio de aceptación: dados 3 personajes registrados (1 Guerrero, 1 Mago y 1 Arquero), cuando el jugador lista sin filtro, entonces se devuelven los 3 ordenados por nombre de la A a la Z, sin distinguir mayúsculas y minúsculas; cuando filtra por la clase Mago, entonces se devuelve únicamente el personaje de clase Mago; si ningún personaje coincide, se devuelve una lista vacía.

- **RF-05** El jugador puede eliminar un personaje existente. Antes de eliminar, el sistema consulta al Sistema de misiones (simulado) si el personaje tiene misión activa.
  - Criterio de aceptación: dado un personaje sin misión activa, cuando el jugador lo elimina, entonces el personaje sale del Registro, deja de aparecer en las consultas y su nombre queda libre para un nuevo personaje.
  - Criterio de rechazo: si el personaje tiene misión activa, se rechaza por RN-03 y el personaje se conserva sin cambios; si el identificador no existe, se rechaza por RN-06. En ambos casos se informa el código de la regla.

## 4. Requerimientos no funcionales

- **RNF-01** La consulta de un personaje (RF-03) y el listado (RF-04) deben responder en 2 segundos o menos en al menos 95 de cada 100 solicitudes de prueba, con hasta 500 personajes registrados.

- **RNF-02** Las operaciones de crear, editar y eliminar (RF-01, RF-02 y RF-05) deben responder en 2 segundos o menos en al menos 95 de cada 100 solicitudes de prueba, con hasta 500 personajes registrados.

- **RNF-03** Todo rechazo debe informar el código de la regla de negocio incumplida (RN-01 a RN-06) en el 100 % de los casos de rechazo.

- **RNF-04** La suite de pruebas unitarias debe incluir al menos 2 casos por cada una de las 6 reglas de negocio (RN-01 a RN-06): un escenario válido y un escenario rechazado o límite, con el 100 % de las pruebas aprobadas.

## 5. Reglas de negocio

- **RN-01** El nombre de un personaje es único en el Registro. La comparación ignora mayúsculas, minúsculas y los espacios al inicio y al final: "Aragorn" y " aragorn " se consideran el mismo nombre.

- **RN-02** El nombre debe tener entre 3 y 20 caracteres y contener solo letras, números y espacios.

- **RN-03** No se puede eliminar un personaje que tenga una misión activa. El dato lo informa el Sistema de misiones (simulado) como un valor sí/no de solo lectura. Un personaje sin misión activa sí puede eliminarse.

- **RN-04** La clase del personaje es un valor de exactamente tres opciones: Guerrero, Mago o Arquero. El jugador indica solo el nombre y la clase; el sistema asigna el identificador, el nivel, la experiencia y los atributos iniciales según esta tabla:

  | Clase | Nivel | Experiencia | Vida | Ataque | Defensa |
  |---|---|---|---|---|---|
  | Guerrero | 1 | 0 | 120 | 14 | 12 |
  | Mago | 1 | 0 | 70 | 20 | 4 |
  | Arquero | 1 | 0 | 90 | 17 | 7 |

- **RN-05** Una vez creado el personaje, su clase, nivel, experiencia, vida, ataque y defensa no se pueden modificar desde este módulo. Lo único editable es el nombre, y toda solicitud de edición que incluya otro dato se rechaza completa.

- **RN-06** Toda operación sobre un personaje (editar, consultar o eliminar) exige un identificador que exista en el Registro. Si no existe, la operación se rechaza y no se modifica ningún dato.

## 6. Supuestos y glosario

- **Supuesto 1**: los personajes se guardan en memoria; al cerrar el programa se pierden.
- **Supuesto 2**: el dato "tiene misión activa" lo informa el Sistema de misiones (simulado) como un valor sí/no por personaje, de solo lectura. Este módulo no crea ni gestiona misiones y no lo modela como entidad.
- **Supuesto 3**: un personaje pertenece a un solo jugador, pero la identidad del jugador (cuenta) queda fuera de alcance.
- **Supuesto 4**: la consola presenta la información; las entidades no muestran mensajes.

Glosario (cada término tiene un solo significado y los sinónimos indicados no se usan):

| Término | Definición | Sinónimos prohibidos |
|---|---|---|
| Personaje | Entidad del juego con identificador, nombre, clase, nivel, experiencia, vida, ataque y defensa. | héroe, avatar, jugador |
| Registro de personajes | Conjunto de todos los personajes registrados; garantiza la unicidad del nombre, asigna el identificador y entrega el listado. | base de datos, lista maestra |
| Jugador | Persona que usa la consola y controla sus personajes. | usuario, cliente |
| Consola | Interfaz de texto del sistema; presenta información y mensajes al jugador. | pantalla, interfaz gráfica |
| Sistema de misiones (simulado) | Actor externo que informa, como valor sí/no, si un personaje tiene misión activa. | módulo de misiones, entidad de misiones |
| Misión activa | Misión aceptada y aún no cerrada por un personaje; solo se conoce como un valor sí/no. | quest, tarea |
| Nombre | Texto de 3 a 20 caracteres (letras, números y espacios), único en el Registro. | alias, apodo |
| Clase | Tipo de personaje: solo existen Guerrero, Mago y Arquero. | profesión, rol |
| Guerrero | Clase resistente de combate cuerpo a cuerpo: mucha vida y defensa. | caballero |
| Mago | Clase frágil de gran ataque: poca vida y poca defensa. | hechicero |
| Arquero | Clase equilibrada de ataque a distancia. | cazador |
| Atributo | Cada uno de los valores numéricos de un personaje: vida, ataque y defensa. | estadística, stat |
| Vida | Número entero mayor que 0; los puntos de vida con que el personaje empieza. | salud, HP |
| Ataque | Número entero mayor que 0 que mide la fuerza ofensiva del personaje. | poder, daño |
| Defensa | Número entero mayor que 0 que mide su resistencia. | armadura |
| Nivel | Número entero que vale 1 al crear el personaje; este módulo no lo modifica. | rango |
| Experiencia | Puntos acumulados por el personaje; vale 0 al crear el personaje y este módulo no la modifica. | XP |
| Identificador | Número entero positivo asignado por el Registro, distinto para cada personaje y nunca reutilizado. | código, ID de usuario |

Límites y errores: toda operación que incumple una regla no modifica ningún dato, y el motivo del rechazo indica el código de la regla (RN) correspondiente.