# Comparación corrida 1 y corrida 2: Gestión de personajes (Equipo 1)

- Corrida 1: `specs/spec_v1.md`, Groq `openai/gpt-oss-120b`, 2 intentos.
- Corrida 2: `specs/spec_final.md`, Groq `openai/gpt-oss-120b`, 2 intentos, 48,1 s. El intento 1 falló por falta de `req_ids` en las entidades (ruido del modelo, igual que en la corrida 1).
- Antes de esta corrida hubo varios intentos que no llegaron al pipeline (error `tool_use_failed` de Groq, y modelos `llama-3.3-70b-versatile` retirado y `qwen3.8-27b` inestable). El primero con la spec final falló por `retorno: Personaje`, una frase de RF-01 y RF-03 que decía "se devuelven" y que se corrigió en la spec.
- Código: el Java (3 archivos) compila y el Python se importa sin errores.

## Estado de los defectos de la corrida 1

| Id | Estado | Evidencia en la corrida 2 |
|---|---|---|
| D-01 | Resuelto | Ya no existe la clase `MisionesSimuladas` ni la relación 1 a 1. El Sistema de misiones aparece solo como actor externo. (Ver D-12: la tabla vacía pasó al Registro.) |
| D-02 | Resuelto | En `01_casos_de_uso.puml` aparece `A2 --> CU_05`. En `04_secuencia_CU-05.puml` el actor participa. |
| D-03 | Resuelto | Existe `RegistroPersonajes`, con relación `1` a `*` hacia `Personaje` y atributo `personajes` en el código. |
| D-04 | Persiste | `clase` sigue siendo `String`. Los valores de las tres clases no aparecen en ningún diagrama ni en el código. La secuencia CU-01 ahora solo dice "asigna identificador y atributos iniciales". |
| D-05 | Resuelto | La secuencia CU-01 ya no fija Aragorn ni los valores del Guerrero. |
| D-06 | Parcial | CU-01, CU-02 y CU-03 ahora mencionan la validación con códigos RN, pero ninguna muestra el flujo de rechazo. Solo CU-05 muestra el rechazo por RN-03. RN-06 no aparece en CU-05. |
| D-07 | Parcial | RN-01 y RN-02 aparecen en las validaciones de CU-01 y CU-02, pero el ER sigue sin restricción de unicidad ni de largo. |
| D-08 | Resuelto | El actor ya está conectado a CU-05. (El CSV sigue sin listar al actor: ver D-17.) |
| D-09 | Resuelto en diagramas | La secuencia CU-02 solo habla de editar el nombre. RN-05, en cambio, no aparece en ningún diagrama (ver D-15). |
| D-10 | Persiste | Los constructores de `Personaje` en Java y Python siguen recibiendo nivel, experiencia, vida, ataque y defensa. Es un límite de la plantilla del pipeline. |
| D-11 | Resuelto | Las entidades ya no "muestran" mensajes. |

## Defectos nuevos de la corrida 2

| Id | Tipo | Dónde (archivo / elemento) | Qué dice la spec | Qué generó el modelo | Causa raíz | Corrección en la spec |
|---|---|---|---|---|---|---|
| D-12 | Invención | `03_er.puml`, entidad `RegistroPersonajes` vacía, con relación `||--o{` hacia Personaje | Sección 1 y Supuesto 1: los personajes viven en memoria. Base de datos fuera de alcance. | Una entidad de ER sin atributos para el Registro. | El pipeline genera una entidad de ER por cada clase del modelo. La spec define el Registro como concepto, pero no dice que no se guarda como dato. | Se puede aclarar en el glosario que el Registro es un componente en memoria y no un dato persistente. Parte del problema es del pipeline. |
| D-13 | Invención / Inconsistencia | `02_clases.puml` y código: `Personaje.obtener_datos()` y `RegistroPersonajes.obtener_personaje()`, ambos devuelven `String` y ambos trazados a RF-03 | RF-03: "el sistema entrega sus datos como un texto". | Dos métodos con la misma responsabilidad. La secuencia CU-03 solo usa el del Registro. | Mi cambio en RF-03 no dice qué componente entrega el texto, y el modelo lo repartió entre los dos. | RF-03: decir que el Registro entrega el texto. |
| D-14 | Mala interpretación | `02_clases.puml` y código: `RegistroPersonajes.verificar_mision_activa()` | RN-03 y RF-05: el Sistema de misiones (simulado) informa si hay misión activa; el sistema se lo pregunta. | Un método del Registro que "verifica" la misión, mientras que la secuencia CU-05 envía la pregunta al actor. Ninguno de los dos diagramas coincide. | La spec dice "el sistema consulta", sin decir que el Registro solo pregunta y que la respuesta viene del actor. | RF-05: "el Registro pregunta al Sistema de misiones (simulado) y este responde sí o no". |
| D-15 | Omisión / Trazabilidad falsa | `trazabilidad_generada.csv`, fila RN-05 | RN-05: no se pueden modificar clase, nivel, experiencia ni atributos; solo el nombre. | El CSV cita `Entidad Personaje`. Ningún diagrama ni método menciona RN-05 y los setters siguen como TODO. | RN-05 es una restricción sobre qué se puede cambiar, y el modelo no encuentra dónde representarla. | Reforzar en RF-02 la línea de rechazo por RN-05. Es una limitación del tipo de diagrama, que se anota en el ADR. |
| D-16 | Omisión | Secuencias CU-02 y CU-05 | RF-02: rechazo por RN-05 si se intenta cambiar otro dato. RF-05: rechazo por RN-06 si el identificador no existe. | CU-02 no menciona RN-05. CU-05 no menciona RN-06. | Cada rechazo está al final de un criterio largo. | Separar un criterio de rechazo por cada regla, para que el modelo cree un flujo por cada una. |
| D-17 | Trazabilidad falsa (incompleta) | `trazabilidad_generada.csv`, filas RN-01, RN-02, RN-03, RN-04, RF-05 | Las reglas RN-01, RN-02 y RN-04 aparecen en las validaciones de CU-01 y CU-02. RN-03 se muestra en CU-05. | El CSV solo lista entidades para RN-01, RN-02 y RN-04, sin los casos de uso ni las secuencias. Para RN-03 omite CU-05, la secuencia y el actor. RF-05 omite al actor. | Los actores y las secuencias del `modelo.json` tienen `req_ids` vacíos o no se usan en el CSV. | No se resuelve con la spec. Se corrige a mano en la verificación del CSV. |

## Qué no se pudo resolver con la spec

- Los métodos no tienen parámetros (`crear_personaje()` no sabe qué personaje ni qué nombre).
- `listar_personajes()` devuelve `List<Object>` en Java y `list` en Python, no una lista de Personaje.
- No hay tipo enumerado para `clase`, así que los tres valores y la tabla de RN-04 no pueden aparecer en el modelo.
- Los constructores reciben los atributos como parámetros (D-10).
- Archivo obsoleto: `salida/codigo/java/MisionesSimuladas.java` es de la corrida 1. El pipeline no borra archivos viejos, y la corrida 2 ya no lo genera. Se eliminó a mano antes del commit de la corrida 2 (no es una edición de un diagrama).