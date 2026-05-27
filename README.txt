================================================================================
INSTRUCCIONES DE EJECUCIÓN - PROYECTO I B NÚMERO 16
Red de Distribución de Agua - Optimización con Grafos
================================================================================

REQUISITOS DEL SISTEMA:
- Java Development Kit (JDK) 8 o superior instalado
- Compilador javac disponible en PATH
- Opcional: JavaFX para visualización gráfica

================================================================================
COMPILACIÓN
================================================================================

OPCIÓN 1: Windows (compile.bat)
------------------------------------
1. Abra cmd o PowerShell
2. Navegue a la carpeta del proyecto: cd ProyectoIB-GrupoXX
3. Ejecute: compile.bat
4. Se creará automáticamente la carpeta 'bin' con los archivos compilados

OPCIÓN 2: Linux/Mac (run.sh)
------------------------------------
1. Abra terminal
2. Navegue a la carpeta del proyecto: cd ProyectoIB-GrupoXX
3. Otorgue permisos: chmod +x run.sh compile.bat
4. Compile: ./compile.bat (o manualmente: javac -d bin src/model/*.java src/controller/*.java src/view/*.java)

OPCIÓN 3: Compilación Manual
------------------------------------
Windows:
  javac -d bin src\model\*.java src\controller\*.java src\view\*.java

Linux/Mac:
  javac -d bin src/model/*.java src/controller/*.java src/view/*.java

================================================================================
EJECUCIÓN
================================================================================

OPCIÓN 1: Después de compilar (Windows)
------------------------------------
java -cp bin controller.Main

OPCIÓN 2: Linux/Mac
------------------------------------
java -cp bin controller.Main

NOTA: El archivo run.sh ejecuta compilación + ejecución automáticamente

================================================================================
ESTRUCTURA DEL PROYECTO
================================================================================

ProyectoIB-GrupoXX/
├── src/                              # Código fuente
│   ├── controller/
│   │   ├── Main.java                # Punto de entrada
│   │   ├── GestorRedAgua.java       # Coordinador principal
│   │   └── GestorArchivos.java      # Manejo de I/O
│   ├── model/
│   │   ├── EstacionAgua.java        # Vértices del grafo
│   │   ├── Tuberia.java             # Aristas del grafo
│   │   ├── GrafoPonderado.java      # Estructura de grafo
│   │   └── AlgoritmosGrafos.java    # BFS, Prim
│   └── view/
│       ├── ConsolaVista.java        # Interfaz CLI
│       └── GrafoVisualizadorFX.java # Interfaz gráfica (opcional)
│
├── bin/                              # Archivos compilados (se crea automáticamente)
│   ├── controller/
│   ├── model/
│   └── view/
│
├── compile.bat                       # Script compilación (Windows)
├── run.sh                            # Script compilación + ejecución
├── README.txt                        # Este archivo
├── INFORME_PROYECTO_16.md           # Documentación detallada
└── presentacion.pptx                # Presentación (opcional)

================================================================================
DESCRIPCIÓN DEL SISTEMA
================================================================================

El proyecto implementa un sistema de optimización para redes de distribución de agua
utilizando dos algoritmos fundamentales:

1. BFS (Búsqueda en Amplitud)
   - Verifica conectividad de la red
   - Complejidad: O(V + E)
   - Valida que todas las estaciones sean alcanzables

2. PRIM (Árbol de Expansión Mínimo)
   - Minimiza el costo total de tuberías
   - Complejidad: O(E log V)
   - Mantiene todas las estaciones conectadas

PATRÓN ARQUITECTÓNICO: MVC (Modelo-Vista-Controlador)

================================================================================
FLUJO DE EJECUCIÓN
================================================================================

1. Main.java → Crea instancias de ConsolaVista y GestorRedAgua
2. GestorRedAgua → Coordina lógica del negocio
3. GestorArchivos → Carga datos de la red (estaciones y tuberías)
4. AlgoritmosGrafos → Ejecuta BFS para validar conectividad
5. AlgoritmosGrafos → Ejecuta Prim para optimización
6. ConsolaVista → Muestra resultados y análisis

================================================================================
ENTRADA DE DATOS
================================================================================

El sistema puede cargar datos de:

1. Archivos de configuración (formato TXT o CSV)
   Ejemplo formato:
   
   ESTACIONES:
   E1,Estación Principal
   E2,Estación Secundaria
   E3,Estación Terciaria
   
   TUBERÍAS:
   E1,E2,150.5
   E2,E3,200.0
   E1,E3,350.0

2. Entrada interactiva por consola
   - Ingrese número de estaciones
   - Ingrese nombre de cada estación
   - Ingrese conexiones (origen, destino, costo)

================================================================================
SALIDA DEL SISTEMA
================================================================================

El sistema genera:

1. Validación de Conectividad
   ✓ Red conexa (BFS exitoso)
   ✗ Red desconectada (existen estaciones aisladas)

2. Análisis de Costo
   - Costo total de la red original
   - Costo optimizado con MST
   - Porcentaje de ahorro

3. Árbol de Expansión Mínimo
   - Lista de tuberías a mantener
   - Eliminación de redundancias
   - Garantía de conectividad con costo mínimo

4. Análisis de Rendimiento
   - Tiempo de ejecución de BFS
   - Tiempo de ejecución de Prim
   - Número de iteraciones
   - Complejidad teórica vs. práctica

================================================================================
ERRORES COMUNES Y SOLUCIONES
================================================================================

ERROR: "javac: command not found"
SOLUCIÓN: 
- Windows: Agregue el JDK bin al PATH del sistema
- Linux/Mac: Instale JDK (apt-get install openjdk-11-jdk)

ERROR: "ClassNotFoundException: controller.Main"
SOLUCIÓN:
- Verifique que la carpeta 'bin' contiene los archivos compilados
- Recompile: javac -d bin src/**/*.java

ERROR: "No se encontraron estaciones"
SOLUCIÓN:
- Cargue un archivo de datos válido
- O ingrese datos por consola

ERROR: "Red desconectada - No se puede ejecutar Prim"
SOLUCIÓN:
- Verifique conectividad con BFS
- Agregue tuberías faltantes para conectar componentes

================================================================================
VALIDACIONES DEL SISTEMA
================================================================================

✓ Verifica que todas las estaciones tengan identificadores únicos
✓ Valida que los pesos de tuberías sean números positivos
✓ Comprueba conectividad mediante BFS
✓ Asegura que MST no contiene ciclos
✓ Verifica que MST tiene exactamente (V-1) aristas
✓ Valida que el MST conecta todos los vértices

================================================================================
NOTAS ADICIONALES
================================================================================

1. RENDIMIENTO:
   - Para redes < 1000 estaciones: Tiempo de respuesta < 100ms
   - Para redes > 10000 estaciones: Considere paralelización

2. MEMORIA:
   - Lista de adyacencia: O(V + E) espacial
   - Recomendado: Al menos 512 MB de RAM

3. VISUALIZACIÓN:
   - Opcional: GrafoVisualizadorFX requiere JavaFX
   - Para habilitar: Agregar JavaFX SDK al CLASSPATH

4. ESCALABILIDAD:
   - Algoritmo de Prim es O(E log V), eficiente para grafos densos
   - Para grafos muy grandes, considere Kruskal con Union-Find

================================================================================
CONTACTO Y SOPORTE
================================================================================

Para dudas sobre la compilación o ejecución:
- Verifique que Java esté correctamente instalado
- Consulte el INFORME_PROYECTO_16.md para documentación técnica
- Revise los comentarios en el código fuente

Fecha de elaboración: Mayo 26, 2026
Proyecto Número: 16
Período Académico: 2025 A

================================================================================
