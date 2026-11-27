# Módulo: Gestión de personajes

## 1. Contexto y alcance

RPG Manager es un sistema de consola para administrar personajes de un juego de rol. Este módulo resuelve un problema concreto: hoy no existe un lugar único donde el jugador registre sus personajes, vea sus atributos y los mantenga ordenados. El módulo permite crear, consultar, editar y eliminar personajes. Cada personaje pertenece a una de tres clases (Guerrero, Mago o Arquero) y recibe atributos iniciales según su clase.

El módulo es autocontenido. Su propio concepto de Personaje tiene solo identificador, nombre, clase, nivel, experiencia, vida, ataque y defensa. Del módulo de misiones solo necesita saber si un personaje tiene una misión activa; ese dato lo entrega un componente simulado como un valor sí/no (ver Supuestos y glosario).

Quedan fuera de alcance: las cuentas de jugador y la sesión, el inventario y el equipamiento, el combate, las misiones, la ganancia de experiencia y la subida de nivel, el ranking, la persistencia en base de datos y la interfaz gráfica. Los personajes se guardan en memoria mientras el programa está en ejecución. El game master y el administrador del juego son interesados del proyecto, pero este módulo no define operaciones exclusivas para ellos.

Esta versión parte del backlog de Scrum del equipo 1 (gestión de personajes).

## 2. Actores

- **Jugador**: persona que usa el sistema de consola para crear, consultar, editar y eliminar los personajes.
- **Sistema de misiones (simulado)**: origen simulado del dato "tiene misión activa" de cada personaje; no requiere integración real con otro módulo.

## 3. Requerimientos funcionales

- **RF-01** El jugador puede crear un personaje indicando un nombre y una clase (Guerrero, Mago o Arquero).
  - Criterio de aceptación: dado el nombre "Aragorn", que no está en uso, y la clase Guerrero, cuando el jugador crea el personaje, entonces se registra con identificador propio, nivel 1, experiencia 0, vida 120, ataque 14 y defensa 12; si el nombre ya existe (RN-01), no cumple el formato (RN-02) o la clase no es válida (RN-04), no se crea el personaje y se informa la regla incumplida.

- **RF-02** El jugador puede editar el nombre de un personaje existente.
  - Criterio de aceptación: dado el personaje "Aragorn" y el nuevo nombre "Strider", que no está en uso, cuando el jugador edita el nombre, entonces el personaje queda con el nombre "Strider" y conserva su identificador, clase y atributos; si el nuevo nombre ya pertenece a otro personaje (RN-01), no cumple el formato (RN-02) o se intenta cambiar la clase o un atributo (RN-05), no se modifica ningún dato y se informa la regla incumplida.

- **RF-03** El jugador puede consultar los datos de un personaje por su identificador.
  - Criterio de aceptación: dado un personaje existente, cuando el jugador lo consulta, entonces se muestran identificador, nombre, clase, nivel, experiencia, vida, ataque y defensa; si el identificador no existe, se informa que el personaje no existe y no se modifica ningún dato.

- **RF-04** El jugador puede listar todos los personajes registrados, con la opción de filtrar por clase.
  - Criterio de aceptación: dados 3 personajes registrados (1 Guerrero, 1 Mago y 1 Arquero), cuando el jugador lista sin filtro, entonces se muestran los 3 ordenados por nombre de la A a la Z; cuando filtra por la clase Mago, entonces se muestra únicamente el personaje de clase Mago; si ningún personaje coincide, se muestra una lista vacía.

- **RF-05** El jugador puede eliminar un personaje existente.
  - Criterio de aceptación: dado un personaje sin misión activa, cuando el jugador lo elimina, entonces deja de aparecer en las consultas y su nombre queda libre para un nuevo personaje; dado un personaje con misión activa, la eliminación se rechaza por RN-03, el personaje se conserva sin cambios y se informa la regla incumplida.

## 4. Requerimientos no funcionales

- **RNF-01** La consulta de un personaje (RF-03) y el listado (RF-04) deben responder en 2 segundos o menos en al menos 95 de cada 100 solicitudes de prueba, con hasta 500 personajes registrados.

- **RNF-02** Las operaciones de crear, editar y eliminar (RF-01, RF-02 y RF-05) deben responder en 2 segundos o menos en al menos 95 de cada 100 solicitudes de prueba, con hasta 500 personajes registrados.

- **RNF-03** Todo mensaje de rechazo debe incluir el código de la regla de negocio incumplida (por ejemplo, RN-01) en el 100 % de los casos de rechazo.

- **RNF-04** La suite de pruebas unitarias debe incluir al menos 2 casos por cada una de las 5 reglas de negocio (RN-01 a RN-05): un escenario válido y un escenario rechazado o límite, con el 100 % de las pruebas aprobadas.

## 5. Reglas de negocio

- **RN-01** El nombre de un personaje es único en el sistema. La comparación ignora mayúsculas, minúsculas y los espacios al inicio y al final: "Aragorn" y " aragorn " se consideran el mismo nombre.

- **RN-02** El nombre debe tener entre 3 y 20 caracteres y contener solo letras, números y espacios.

- **RN-03** No se puede eliminar un personaje que tenga una misión activa. Un personaje sin misión activa sí puede eliminarse.

- **RN-04** La clase del personaje debe ser exactamente una de estas: Guerrero, Mago o Arquero. Al crear el personaje, su vida, ataque y defensa iniciales dependen de la clase, según la tabla del glosario; su nivel inicial es 1 y su experiencia inicial es 0.

- **RN-05** Una vez creado el personaje, su clase, nivel, experiencia y atributos (vida, ataque y defensa) no se pueden modificar desde este módulo. Lo único editable es el nombre.

## 6. Supuestos y glosario

- **Supuesto 1**: los personajes se guardan en memoria; al cerrar el programa se pierden.
- **Supuesto 2**: el dato "tiene misión activa" lo entrega el sistema de misiones simulado como un valor sí/no por personaje; este módulo no crea ni gestiona misiones.
- **Supuesto 3**: un personaje pertenece a un solo jugador, pero la identidad del jugador (cuenta) queda fuera de alcance.

Glosario (cada término tiene un solo significado y los sinónimos indicados no se usan):

| Término | Definición | Sinónimos prohibidos |
|---|---|---|
| Personaje | Entidad del juego con identificador, nombre, clase, nivel, experiencia, vida, ataque y defensa. | héroe, avatar, jugador |
| Jugador | Persona que usa el sistema y controla sus personajes. | usuario, cliente |
| Clase | Tipo de personaje. Solo existen Guerrero, Mago y Arquero. | profesión, rol |
| Guerrero | Clase resistente de combate cuerpo a cuerpo: mucha vida y defensa. | caballero |
| Mago | Clase frágil de gran ataque: poca vida y poca defensa. | hechicero |
| Arquero | Clase equilibrada de ataque a distancia. | cazador |
| Atributo | Cada uno de los valores numéricos de un personaje: vida, ataque y defensa. | estadística, stat |
| Vida | Número entero mayor que 0; los puntos de vida con que el personaje empieza. | salud, HP |
| Ataque | Número entero mayor que 0 que mide la fuerza ofensiva del personaje. | poder, daño |
| Defensa | Número entero mayor o igual que 0 que mide su resistencia. | armadura |
| Nivel | Número entero que vale 1 al crear el personaje; este módulo no lo modifica. | rango |
| Experiencia | Puntos acumulados por el personaje; vale 0 al crear el personaje y este módulo no la modifica. | XP |
| Identificador | Número entero positivo generado por el sistema, distinto para cada personaje y nunca reutilizado. | código, ID de usuario |
| Misión activa | Misión aceptada y aún no cerrada por un personaje. El sistema simulado la informa como sí/no. | quest, tarea |

Atributos iniciales por clase (nivel 1, experiencia 0):

| Clase | Vida | Ataque | Defensa |
|---|---|---|---|
| Guerrero | 120 | 14 | 12 |
| Mago | 70 | 20 | 4 |
| Arquero | 90 | 17 | 7 |

Límites y errores: toda operación que incumple una regla no modifica ningún dato, y el motivo del rechazo indica el código de la regla (RN) correspondiente.
