# Intentos fallidos antes de la corrida 2

Evidencia del proceso para `ADR-001.md` (secciones Decisión punto 8, Consecuencias > Proceso y Alternativa 4). Los errores no se esconden: se documentan.

- Spec: `specs/spec_final.md` (distintas formas, ver columna "Spec").
- Proveedor: Groq. El pipeline (`spec2code/`, `generar.py`) no se modificó.
- Los 10 intentos de abajo fallaron en `extract.py`, línea 36 (`estructurado.invoke`), es decir, antes de generar nada. Por eso no produjeron archivos en `salida/`. Como el error lo lanza la API de Groq y no el análisis del modelo, el reintento automático del pipeline no se activa y `--reintentos 3` no cambia el resultado.
- La corrida válida, con `openai/gpt-oss-120b`, es la del intento 11. Quedó registrada en `salida/reporte.md` (2 intentos al LLM, 48,1 s).

## Qué spec se usó en cada grupo

| Spec | Descripción |
|---|---|
| A | Spec final larga: glosario de 18 términos con sinónimos prohibidos, RF-01 y RF-03 con "se devuelven", comillas dobles en los ejemplos. |
| B | Spec acortada: glosario de 11 términos sin sinónimos y RF-01 y RF-03 reformulados ("se informa el identificador", "se entrega como un texto"). Comillas dobles todavía. |
| C | Igual que B, con las comillas dobles sustituidas por simples (Aragorn, Strider, ' aragorn '). |

## Intentos

| N.º | Spec | Modelo | Error | Qué se observó | Relación con el ADR |
|---|---|---|---|---|---|
| 1 y 2 | A | `openai/gpt-oss-120b` | 400 `tool_use_failed`: Failed to parse tool call arguments as JSON | El modelo ya proponía `RegistroDePersonajes`, pero el JSON salió roto, cortado en `relaciones`. | Alternativa 4. |
| 3 | A | `openai/gpt-oss-20b` | 400 `tool_use_failed` (igual) | Mismo error con un modelo menor. | Alternativa 4. |
| 4 | A | `openai/gpt-oss-120b` con `--reintentos 3` | 400 `tool_use_failed` (igual) | Falló ya en el intento 1 de 4. Aumentar reintentos no sirve contra este error. | Consecuencias > Proceso. |
| 5 | A | `llama-3.3-70b-versatile` | 404 `model_not_found` | El modelo por defecto del `.env.example` ya no existe en la cuenta. Groq anunció su retiro con cierre el 16 de agosto de 2026. | Consecuencias > Proceso. |
| 6 | A | `qwen/qwen3.8-27b` | 400 `tool_use_failed`: Failed to call a function | El modelo se desordenó y copió trozos de la spec dentro de `req_ids` del actor. | Consecuencias > Proceso. |
| 7 | A | `openai/gpt-oss-120b` | 400: tool call validation failed (`retorno` debe ser uno de ninguno, texto, entero, decimal, booleano, fecha, lista) | El modelo escribió `"retorno": "Personaje"` en `crear_personaje` y `obtener_personaje`. | **Decisión punto 8.** Causa en la spec: RF-01 y RF-03 decían "se devuelven". El esquema solo admite tipos básicos (README, sección 9). |
| 8 | B | `openai/gpt-oss-120b` | 400 `tool_use_failed`: Failed to parse tool call arguments as JSON | El error de `retorno` desapareció (`crear_personaje` devuelve `entero`, `consultar_personaje` devuelve `texto`). Ya salen `RegistroPersonajes` y el actor conectado a CU-05. El JSON se rompe al final, en las secuencias. | **Decisión punto 8**: confirma que el cambio en RF-01 y RF-03 corrigió ese error. |
| 9 y 10 | B | `openai/gpt-oss-120b` | 400 `tool_use_failed` (igual) | Dos intentos más con la misma spec. El JSON se rompe en puntos distintos (en `eliminar_personaje` y en `listar_personajes`). | Alternativa 4 y Decisión punto 8. |
| 11 | C | `openai/gpt-oss-120b` | Sin error | Corrida válida: 2 intentos al LLM (el intento 1 falló por falta de `req_ids` en las entidades) y salida completa. Es la corrida 2. | Consecuencias. |

## Qué se puede afirmar y qué no

- **Confirmado:** el error de `retorno: Personaje` (intento 7) tuvo causa en la redacción de la spec, y desapareció al reformular RF-01 y RF-03 (intento 8).
- **Confirmado:** `llama-3.3-70b-versatile` ya no está disponible en la cuenta (intento 5).
- **No confirmado:** por qué el JSON salía roto en los intentos 1 a 4, 6 y 8 a 10. Groq recorta el texto de `failed_generation` en el mensaje de error, así que no se puede ver el punto exacto del fallo.
- **No confirmado:** qué cambio permitió el intento 11. Entre el intento 10 y el 11 solo se sustituyeron las comillas dobles por simples, pero la spec acortada también se había introducido antes (intentos 8 a 10) y no funcionó, y el fallo de Groq es intermitente. Puede haber sido ese cambio o simple variación del modelo.
- Hubo además un error de entorno sin relación con el modelo: `ModuleNotFoundError: No module named 'pydantic'`, por activar un entorno virtual vacío. Se resolvió activando el entorno donde estaban instaladas las dependencias.