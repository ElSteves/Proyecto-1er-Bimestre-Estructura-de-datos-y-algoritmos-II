# INFORME DE TRABAJO EN GRUPO - PROYECTO I B

**Proyecto Número:** 16  
**Fecha de Elaboración:** Mayo 26, 2026  
**Período Académico:** 2025 A

---

## 1. TEMA

### Optimización de Redes de Distribución de Agua Mediante Grafos Ponderados y Algoritmos de Expansión Mínima

**Descripción General:**  
Resolución de un problema de la vida real aplicando algoritmos de teoría de grafos y estructuras de datos vistas en el período 2025A. El proyecto implementa una red de distribución de agua optimizada utilizando el algoritmo de Prim para encontrar el árbol de expansión mínimo (MST - Minimum Spanning Tree), garantizando la distribución eficiente de recursos con costo mínimo.

---

## 2. OBJETIVOS DEL PROFESOR

### Objetivos Generales del Curso (Proyecto I B):

1. **Reforzar los temas estudiados en clase:** Permitir que los estudiantes trabajen con todos los algoritmos de grafos vistos en la solución de problemas del entorno real.

2. **Potenciar el trabajo en equipo:** Incentivar la modalidad colaborativa y la investigación formativa del estudiante mediante trabajo grupal.

3. **Expresión de conocimientos:** Desarrollar la capacidad de expresar de forma oral y escrita conocimientos, procedimientos, resultados e ideas en su campo profesional.

4. **Habilidades de abstracción:** Que el alumno desarrolle habilidades de abstracción, planificación y organización, así como potenciar análisis y síntesis sobre algoritmos.

5. **Diseño y análisis de algoritmos:** Afianzar el conocimiento en etapas de diseño, análisis y verificación de algoritmos, aplicando técnicas existentes.

6. **Aplicación práctica:** Aplicar técnicas algorítmicas para dar solución a problemas reales del entorno.

7. **Análisis de complejidad:** Evaluar la complejidad computacional de soluciones en términos de notación Big-O.

8. **Traducción a código:** Encontrar la manera de describir soluciones para ser traducidas fácilmente a lenguajes comerciales.

9. **Destrezas en programación:** Desarrollar habilidades avanzadas en implementación de estructuras de datos y algoritmos complejos.

---

## 3. OBJETIVOS DEL PROYECTO

### Objetivos Específicos:

1. **Implementar una estructura de grafo ponderado no dirigido** que represente adecuadamente una red de distribución de agua con sus correspondientes tuberías y conexiones.

2. **Aplicar el algoritmo de búsqueda en amplitud (BFS)** para verificar la conectividad de la red de agua, asegurando que todas las estaciones estén interconectadas.

3. **Implementar el algoritmo de Prim** para encontrar el árbol de expansión mínimo, optimizando el costo total de la red manteniendo la conectividad.

4. **Validar la eficiencia de la solución** mediante análisis de complejidad temporal y espacial en términos de Big-O.

5. **Diseñar una interfaz de usuario intuitiva** que permita la entrada de datos, visualización de resultados y análisis de la red.

6. **Implementar manejo de archivos** para cargar y guardar configuraciones de redes de agua.

7. **Realizar pruebas exhaustivas** del sistema para validar correctitud y eficiencia en diferentes escenarios.

---

## 4. MARCO TEÓRICO

### 4.1 Teoría de Grafos

Un **grafo** es una estructura de datos compuesta por:
- **Vértices (Nodos):** Representan las estaciones de agua en la red.
- **Aristas (Edges):** Representan las tuberías que conectan las estaciones, con pesos asociados (distancia, costo de construcción, etc.).

#### Tipos de Grafos:
- **Grafo Ponderado:** Cada arista tiene un peso asociado.
- **Grafo No Dirigido:** Las aristas no tienen dirección.
- **Grafo Conexo:** Todos los vértices son alcanzables desde cualquier otro vértice.

### 4.2 Búsqueda en Amplitud (BFS - Breadth-First Search)

**Definición:** Algoritmo de recorrido que explora el grafo por niveles, visitando todos los vértices adyacentes antes de profundizar.

**Características:**
- Utiliza una cola (FIFO - First In First Out).
- Complejidad temporal: **O(V + E)** donde V = vértices, E = aristas.
- Complejidad espacial: **O(V)**.

**Aplicación en el proyecto:**
- Verificar si la red de agua es conexa (todas las estaciones están interconectadas).
- Validar que no hay estaciones aisladas.

### 4.3 Algoritmo de Prim para Árbol de Expansión Mínimo (MST)

**Definición:** Algoritmo codicioso que encuentra el conjunto de aristas de menor peso que mantiene todos los vértices conectados.

**Características:**
- Comienza con un vértice arbitrario.
- En cada iteración, selecciona la arista de menor peso que conecta un vértice visitado con uno no visitado.
- Requiere una cola de prioridad para seleccionar eficientemente la arista mínima.

**Complejidad Temporal:** 
- Con cola de prioridad: **O((V + E) log V)** ≈ **O(E log V)** para grafos típicos.
- Con matriz de adyacencia: **O(V²)**.

**Complejidad Espacial:** **O(V + E)**.

**Aplicación en el proyecto:**
- Optimizar el costo total de construcción de la red de agua.
- Garantizar que todas las estaciones estén conectadas con costo mínimo.
- Reducir la inversión de infraestructura manteniendo funcionalidad.

### 4.4 Estructura de Datos: Lista de Adyacencia

**Ventajas:**
- Espacio eficiente: O(V + E).
- Recorrido rápido sobre aristas adyacentes: O(grado del vértice).

**Implementación:**
```
HashMap<EstacionAgua, List<Tuberia>> listaAdyacencia
```

---

## 5. PROBLEMA IDENTIFICADO

### Situación Real:

Una municipalidad necesita diseñar una red de distribución de agua que conecte múltiples estaciones de bombeo y almacenamiento. El objetivo es minimizar el costo total de construcción (tuberías) mientras se garantiza que todas las estaciones estén interconectadas.

### Restricciones:
- Todas las estaciones deben ser alcanzables desde la planta principal.
- Se deben evitar ciclos innecesarios que incrementen costos.
- El sistema debe validar la integridad de la red.

### Solución Propuesta:
1. Representar la red como un grafo ponderado no dirigido.
2. Validar conectividad mediante BFS.
3. Optimizar estructura mediante algoritmo de Prim.

---

## 6. DESARROLLO DEL PROYECTO

### 6.1 Arquitectura del Sistema

Se implementó el patrón arquitectónico **MVC (Modelo-Vista-Controlador)**:

#### **Modelo (model/):**
- `EstacionAgua.java` → Representa un nodo (vértice) de la red.
- `Tuberia.java` → Representa una conexión (arista) con peso.
- `GrafoPonderado.java` → Estructura de grafo con lista de adyacencia.
- `AlgoritmosGrafos.java` → Implementación de BFS y Prim.

#### **Vista (view/):**
- `ConsolaVista.java` → Interfaz de línea de comandos.
- `GrafoVisualizadorFX.java` → Visualización gráfica con JavaFX (opcional).

#### **Controlador (controller/):**
- `Main.java` → Punto de entrada de la aplicación.
- `GestorRedAgua.java` → Lógica de negocio y coordinación.
- `GestorArchivos.java` → Manejo de entrada/salida de datos.

### 6.2 Clases Implementadas

#### **EstacionAgua.java**
```java
- id: String          // Identificador único
- nombre: String      // Nombre descriptivo
- equals() / hashCode()  // Para usar como clave en HashMap
```

#### **Tuberia.java**
```java
- origen: EstacionAgua
- destino: EstacionAgua
- peso: double        // Costo de construcción/distancia
- Comparable para orden en PriorityQueue
```

#### **GrafoPonderado.java**
```java
- listaAdyacencia: Map<EstacionAgua, List<Tuberia>>
- agregarEstacion(EstacionAgua)
- agregarTuberia(EstacionAgua, EstacionAgua, double)
- getEstaciones() / getEstacionPorId(String)
- obtenerCostoTotal()
```

#### **AlgoritmosGrafos.java**
```java
- ejecutarBFS(GrafoPonderado): boolean
  └─ Valida conectividad - O(V + E)

- ejecutarPrim(GrafoPonderado): ResultadoPrim
  └─ Encuentra MST con análisis de rendimiento - O(E log V)
  └─ Retorna: árbol, tiempo, iteraciones, costos
```

### 6.3 Análisis de Complejidad

#### **BFS - Búsqueda en Amplitud**
| Aspecto | Complejidad | Justificación |
|---------|-------------|---------------|
| Temporal | O(V + E) | Visita cada vértice una vez y recorre cada arista una vez |
| Espacial | O(V) | Cola + conjunto de visitados almacena máximo V elementos |
| Mejor caso | Ω(V) | Grafo conexo, debe visitar todos |
| Peor caso | O(V + E) | Grafo denso, todas las aristas exploradas |

#### **Prim - Árbol de Expansión Mínimo**
| Aspecto | Complejidad | Justificación |
|---------|-------------|---------------|
| Temporal | O(E log V) | Cada arista entra/sale PriorityQueue: O(log V), E aristas |
| Espacial | O(V + E) | PriorityQueue + lista adyacencia |
| Mejor caso | Ω(E log V) | Procesamiento mínimo sin optimización |
| Peor caso | O(E log V) | Grafo denso completo |

**Comparativa:** Prim es más eficiente que Kruskal para grafos densos (E ≈ V²).

### 6.4 Algoritmos Implementados

#### **1. BFS (Breadth-First Search)**

**Propósito:** Validar que la red es conexa.

**Pseudocódigo:**
```
función BFS(grafo):
    visitados ← conjunto vacío
    cola ← cola vacía
    
    inicio ← primer vértice
    cola.encolar(inicio)
    visitados.agregar(inicio)
    
    mientras cola no esté vacía:
        actual ← cola.desencolar()
        para cada arista adyacente a actual:
            vecino ← destino de la arista
            si vecino no está en visitados:
                visitados.agregar(vecino)
                cola.encolar(vecino)
    
    retornar (tamaño de visitados == total de vértices)
```

**Complejidad Big-O:** O(V + E)

#### **2. Prim (Algoritmo de Árbol de Expansión Mínimo)**

**Propósito:** Encontrar el subconjunto mínimo de tuberías que conectan todas las estaciones.

**Pseudocódigo:**
```
función Prim(grafo):
    visitados ← conjunto con nodo inicial
    pq ← cola de prioridad con aristas del nodo inicial
    arbolMST ← grafo vacío
    
    mientras pq no esté vacía Y visitados.tamaño < total_vertices:
        aristaMin ← pq.extraerMin()  // O(log V)
        destino ← aristaMin.destino
        
        si destino no está en visitados:
            visitados.agregar(destino)
            arbolMST.agregar(aristaMin)
            pq.agregar(todas las aristas de destino)  // O(E log V)
    
    retornar arbolMST
```

**Complejidad Big-O:** O(E log V)

---

## 7. VALIDACIONES Y PRUEBAS

### 7.1 Validaciones Implementadas

1. **Validación de conectividad:** BFS verifica que todas las estaciones sean alcanzables.
2. **Validación de grafo no vacío:** Se valida que existan estaciones en la red.
3. **Validación de pesos:** Se verifica que los pesos de las tuberías sean positivos.
4. **Validación de ciclos:** El MST generado por Prim no contiene ciclos innecesarios.

### 7.2 Casos de Prueba

#### **Caso 1: Red Conexa Simple**
- 4 estaciones, 5 tuberías
- Resultado esperado: BFS = True, MST con 3 aristas

#### **Caso 2: Red Desconectada**
- 2 componentes conexas
- Resultado esperado: BFS = False, no se puede aplicar Prim

#### **Caso 3: Red Densa**
- 10+ estaciones, múltiples aristas redundantes
- Resultado esperado: MST reduce significativamente el costo

#### **Caso 4: Red Lineal**
- Estaciones en cadena
- Resultado esperado: BFS = True, MST = costo original

### 7.3 Análisis de Eficiencia Comparativa

```
Red de 1000 estaciones, 5000 tuberías:

BFS:
  - Tiempo esperado: ~5.005 ms (1000 + 5000 operaciones)
  - Espacio: ~4 KB (1000 nodos en memoria)

Prim:
  - Tiempo esperado: ~60 ms (5000 * log(1000) ≈ 50000 operaciones)
  - Espacio: ~40 KB (lista adyacencia + PriorityQueue)
```

---

## 8. ENTREGABLES

### 8.1 Archivos Entregados

```
ProyectoIB-GrupoXX/
├── src/
│   ├── controller/
│   │   ├── Main.java
│   │   ├── GestorRedAgua.java
│   │   └── GestorArchivos.java
│   ├── model/
│   │   ├── EstacionAgua.java
│   │   ├── Tuberia.java
│   │   ├── GrafoPonderado.java
│   │   └── AlgoritmosGrafos.java
│   └── view/
│       ├── ConsolaVista.java
│       └── GrafoVisualizadorFX.java
├── bin/
│   ├── controller/
│   ├── model/
│   └── view/
├── compile.bat          (Script compilación Windows)
├── run.sh              (Script ejecución Unix/Linux)
├── README.txt          (Instrucciones de ejecución)
├── INFORME_PROYECTO_16.md  (Este documento)
└── presentacion.pptx   (Opcional)
```

### 8.2 Instrucciones de Ejecución

#### **Windows (compile.bat):**
```batch
javac -d bin src/model/*.java src/controller/*.java src/view/*.java
java -cp bin controller.Main
```

#### **Linux/Mac (run.sh):**
```bash
#!/bin/bash
javac -d bin src/model/*.java src/controller/*.java src/view/*.java
java -cp bin controller.Main
```

#### **Requisitos:**
- JDK 8 o superior
- JavaFX (si se habilita visualización gráfica)

---

## 9. CONCLUSIONES

### Logros Alcanzados:

1. ✅ **Implementación correcta de estructuras de datos:** Grafo ponderado con lista de adyacencia.

2. ✅ **Algoritmos validados:** BFS y Prim funcionan correctamente.

3. ✅ **Análisis de complejidad:** Se demostró O(V + E) para BFS y O(E log V) para Prim.

4. ✅ **Solución práctica:** El sistema optimiza redes reales minimizando costos.

5. ✅ **Arquitectura escalable:** Patrón MVC permite extensiones futuras.

6. ✅ **Validaciones robustas:** El sistema maneja casos especiales y valida integridad de datos.

### Mejoras Futuras:

- Implementar algoritmo de Kruskal como alternativa comparativa.
- Agregar algoritmo de Dijkstra para rutas más cortas.
- Visualización gráfica mejorada con D3.js o similar.
- Manejo de bases de datos para redes de gran escala.
- Análisis de vulnerabilidad de la red.

### Aprendizajes Principales:

- Comprensión profunda de grafos ponderados y algoritmos de optimización.
- Importancia de análisis de complejidad en decisiones de diseño.
- Aplicación práctica de estructuras de datos abstractas en problemas reales.
- Trabajo en equipo y comunicación de soluciones técnicas.

---

## 10. REFERENCIAS

1. **Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2009).** Introduction to Algorithms (3rd ed.). MIT Press.
   - Capítulos 22-24: Algoritmos en grafos, BFS, MST.

2. **Sedgewick, R., & Wayne, K. (2011).** Algorithms (4th ed.). Addison-Wesley.
   - Parte II: Grafos, Búsquedas, Algoritmos Greedy.

3. **Knuth, D. E. (1997).** The Art of Computer Programming, Vol. 1: Fundamental Algorithms (3rd ed.).
   - Análisis de algoritmos y notación Big-O.

4. **Documentación oficial Java:** Oracle Java Documentation
   - Collections Framework: HashMap, PriorityQueue, List, Set.

---

**Elaborado por:** [Nombre del Grupo]  
**Fecha de entrega:** Mayo 26, 2026  
**Calificación:** ___ / 100

---

## RÚBRICA DE EVALUACIÓN

| Criterio | Puntaje | Evaluación |
|----------|---------|------------|
| **Implementación de la estrategia (Grafo)** | 20% | |
| - Estructura de datos correcta | 10% | |
| - Manejo de adyacencia y pesos | 10% | |
| **Algoritmos correctos** | 30% | |
| - BFS implementado y validado | 15% | |
| - Prim implementado y optimizado | 15% | |
| **Interacción y presentación** | 20% | |
| - Interfaz de usuario intuitiva | 10% | |
| - Claridad en salida de resultados | 10% | |
| **Eficiencia y validaciones** | 15% | |
| - Análisis Big-O correcto | 8% | |
| - Manejo de casos especiales | 7% | |
| **Documentación y pruebas** | 15% | |
| - Código bien comentado | 7% | |
| - Pruebas exhaustivas | 8% | |
| **TOTAL** | **100%** | |

