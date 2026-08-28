EventoUniversitario: clase principal que representa un evento. Permite asignar una sala, crear actividades asociadas y mostrar los datos del evento. Lleva un contador estático de la cantidad total de eventos creados.
Funciones
1. Creación de eventos universitarios (gratuitos y pagos).
2. Uso del constructor copia para duplicar eventos existentes.
3. Conteo de la cantidad total de eventos creados (contador estático).
4. Creación de estudiantes.
5. Creación de una sala y asignación a un evento.
6. Creación de una actividad (Taller) dentro de un evento.
7. Inscripción de varios estudiantes a la misma actividad.
8. Visualización de los datos del evento y sus actividades por consola.

¿Que funcionesse utilzaron?
Primero se crean dos eventos universitarios: uno de "Consulta de programación" con un costo de $15000, y otro de "Consulta de Java" que es gratuito. A partir del primer evento se crea una copia utilizando el constructor copia, y lo mismo se hace con el segundo evento, generando así dos eventos duplicados. Luego se muestran por consola los datos de los cuatro eventos (los dos originales y sus dos copias), y se imprime la cantidad total de eventos universitarios que fueron creados hasta el momento, usando el contador estático de la clase.
Después se crean tres estudiantes: Juan Pérez, Ana Gómez y María García, cada uno con su legajo correspondiente.
Luego se crea un tercer evento universitario, "Consulta de matemática", y se le crea una sala llamada "Aula LISUN", que queda asignada a ese evento. Sobre ese mismo evento se crea una actividad de tipo Taller, "Taller de matemáticas", con cupo para 10 personas.
Una vez creada la actividad, se inscriben los tres estudiantes creados anteriormente a ese taller. Finalmente, se muestran por consola los datos del evento "Consulta de matemática", incluyendo la sala asignada, la actividad creada y los estudiantes inscriptos en ella

Ejecucion
1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase App.java (botón Run).
3. La salida se muestra por consola con los datos de los eventos, actividades e inscripciones creados.

