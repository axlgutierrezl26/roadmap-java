# Clases inmutables
Es una clase cuyo estado no puede cambiar despues de crear el objeto.</br>
Cuando utilizarlas:</br>
1. Objetos de valor (Value Objects): Money, Address, DNI, Email, Coordinate
2. Configuracion: Parametros de conexion, configuracion de una aplicacion.
3. Datos compartidos entre hilos: Objetos usadados en aplicaciones concurrentes.
4. Claves de un Map o elementos de un Set: Objetos usados en HasMap o HashSet
5. DTOs que no deben modificarse: Respuesta de APIs o Eventos.
