# Reporte de la corrida

- Fecha: 2026-11-26 19:45
- Spec: `specs\spec_v1.md`
- Origen del modelo: LLM groq / openai/gpt-oss-120b
- Intentos al LLM: 2
- Duración de la extracción: 53.0 s

## Revisión de la spec (sin LLM)

- Sin observaciones.

## Validación del modelo generado

Intento 1 fallido:
  - Entidad Personaje no indica req_ids (trazabilidad).
  - Entidad MisionesSimuladas no indica req_ids (trazabilidad).

## Cobertura declarada por el modelo

- Requerimientos con elementos asociados: 10 de 14
- Todos los RF y RN tienen algún elemento asociado.

> Que el modelo *declare* cubrir un requerimiento no significa que lo cubra bien.
> Verifica cada fila de `trazabilidad_generada.csv` contra la spec y los diagramas.
