Proyecto de Recuperación RA1 - Fundamentos de Kotlin
Este proyecto contiene la resolución de los ejercicios y el proyecto final necesarios para superar el Resultado de Aprendizaje 1 (RA1) del módulo Desarrollo inteligente de aplicaciones móviles.

📋 Objetivos Cumplidos
El proyecto demuestra el dominio de las siguientes capacidades:



Configuración del entorno de desarrollo y ejecución de programas básicos.


Uso de sintaxis moderna, tipos de datos, condicionales y bucles.


Creación de funciones puras y expresiones lambda.


Implementación de Programación Orientada a Objetos (POO).


Manejo seguro de nulos (Null Safety) con operadores como ?:.


Programación funcional y manipulación avanzada de colecciones.


Programación asíncrona mediante el uso de Corutinas.


📁 Estructura del Proyecto
Siguiendo los requisitos del plan, el código se organiza de la siguiente manera:


reto00/: FizzBuzz - Lógica de iteración y condicionales básicos.


reto01/: Lenguaje Hacker - Manipulación de cadenas y mapas.


reto03/: Generador Contraseñas - Uso de funciones y lambdas.


reto04/: Primo/Fibonacci/Par - Expresiones condicionales complejas.


reto06/: PiedraPapelTijera - Implementación de lógica de juegos en POO.


reto12/: Viernes 13 - Manejo de nulos en parámetros de fecha.



reto31/: Abaco - Transformación de datos y colecciones.


analizador/: Analizador de Texto - Métricas de texto usando exclusivamente funciones de orden superior (sin bucles ni condiciones).




cafeteria/: Cafetería - Sistema de preparación de bebidas concurrente con reporte de progreso en tiempo real mediante corrutinas.





Main.kt: Punto de entrada que integra y demuestra todas las funcionalidades.

🛠️ Tecnologías Utilizadas
Kotlin JVM: Lenguaje principal.


Kotlinx Coroutines: Para la gestión de asincronía en el módulo de cafetería.



Programación Funcional: Uso de map, filter, groupBy y sortedBy.


🧪 Ejemplo de Ejecución (Cafetería)
Al ejecutar el sistema de cafetería, se observa la preparación simultánea de pedidos con sus respectivos tiempos:



Café Americano: 2 segundos.


Té Verde: 3 segundos.


Capuchino: 4 segundos.


Chocolate Caliente: 5 segundos
 Todo lo aprendido
Tras la finalización de este proyecto de recuperación, he consolidado los conocimientos fundamentales del ecosistema Kotlin aplicados al desarrollo de aplicaciones móviles. A continuación, detallo los pilares de mi aprendizaje:

1. Dominio de la Sintaxis y Tipado Moderno 


He aprendido a diferenciar y aplicar correctamente la mutabilidad e inmutabilidad mediante el uso preferente de val. La sintaxis idiomática de Kotlin me ha permitido escribir código más legible y conciso, utilizando herramientas como las plantillas de cadenas (String templates) y expresiones condicionales avanzadas.




2. Seguridad frente a Nulos (Null Safety) 


Uno de los aprendizajes más críticos ha sido el manejo seguro de tipos nulos. He integrado con éxito operadores como el operador Elvis (?:) y llamadas seguras, eliminando la posibilidad de errores de tipo NullPointerException en tiempo de ejecución, especialmente en el manejo de datos dinámicos como fechas y entradas de usuario.

3. Cambio de Paradigma: Programación Funcional 


He evolucionado mi forma de programar desde los bucles tradicionales hacia un enfoque funcional. Gracias al Analizador de Texto, he aprendido a procesar grandes volúmenes de datos usando exclusivamente funciones de orden superior como map, filter, groupBy y sortedBy, cumpliendo con la restricción de evitar bucles for y condiciones if directas.



4. Concurrencia con Corutinas 


La implementación del sistema de la Cafetería me ha permitido entender la programación asíncrona no bloqueante. He aprendido a utilizar launch para ejecutar tareas simultáneas y delay para gestionar tiempos de espera en tiempo real, logrando que múltiples procesos reporten su progreso de forma independiente y concurrente.



5. Código Limpio y Estructura Modular 


He aplicado los principios de responsabilidad única y modularidad, organizando el proyecto en paquetes específicos según su funcionalidad. He aprendido que dividir el código en funciones pequeñas y reutilizables no solo facilita el mantenimiento, sino que también mejora la escalabilidad del software.
