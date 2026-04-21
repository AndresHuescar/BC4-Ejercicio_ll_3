Ejercicios Persistencia y bases de datos II

Con el esquema de la Vuelta Ciclista responde a los siguientes ejercicios: 

Ejercicio 3 

Crea un programa que calcule clasificaciones y estadísticas usando consultas SQL con 
JOIN y funciones de agregación: 

1. Clasificación general por puntos:
   
• Para cada ciclista, sumar sus puntos totales en la tabla participacion 
(columna puntos). 

• Mostrar: nombre_ciclista - nombre_equipo - puntos_totales. 

• Ordenar de mayor a menor puntos (TOP 10 si quieres).


2. Clasificación por equipos:
    
• Para cada equipo, sumar los puntos de todos sus ciclistas. 

• Mostrar: nombre_equipo - pais - puntos_equipo. 

• Ordenar por puntos de equipo descendente. 

3. Ranking de etapas largas:
   
Mostrar las 3 etapas con mayor distancia_km, indicando numero, origen, 
destino, distancia_km y la fecha. 
De forma opcional, calcula el promedio de distancia de todas las etapas y 
muestra solo las etapas por encima de esa media. 
