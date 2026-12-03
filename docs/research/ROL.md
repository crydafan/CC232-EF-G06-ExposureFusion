# Ficha de Investigación CS166

## Opciones revisadas

1. Area Minimum Queries (p. 3): consultar el valor mínimo y su coordenada (con desempate determinista) en un rectángulo sobre un mapa 2D fijo, precalculando mínimos por bloques frente al escaneo completo como baseline.
2. R-Trees (p. 18): como alternativa, indexación de rectángulos para consultas de intersección; útil cuando hay muchos rectángulos con bajo solapamiento, pero se degrada con alto solapamiento y resuelve intersección geométrica más que RMQ 2D sobre grilla fija.
3. Priority Search Trees (p. 18): como alternativa, consultas de tres lados sobre puntos con una coordenada de calidad; no cubre directamente rectángulos generales de cuatro lados sobre una matriz.

## Pregunta, hipótesis y alcance

- Pregunta: ¿El preprocesamiento por bloques reduce el costo total de operaciones al consultar mínimos cuando crece el número de ventanas del mapa?
- Hipótesis: Con muchas ventanas relativamente grandes se inspeccionan menos valores por consulta; puede no compensar en pocas consultas pequeñas.
<!-- - Contrato y supuestos: (completar). -->
<!-- - Invariante, complejidad y limitación: (completar). -->

## Referencias

- Brodal, Davoodi, Lewenstein, Raman y Satti (2012), Two Dimensional Range Minimum Queries and Fibonacci Lattices
- cp-algorithms, Sparse Table
- Mertens, Kautz y Van Reeth (2007), Exposure Fusion
- Pat Morin (2013), Open Data Structures
