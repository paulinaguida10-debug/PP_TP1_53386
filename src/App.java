public class App {
    public static void main( String[] args){
        EventoUniversitario evento1 = new EventoUniversitario("111", "Consulta de programación", 15000, false);
        EventoUniversitario evento2 = new EventoUniversitario("122", "Consulta de Java", 0, true);
        EventoUniversitario copia1 = new EventoUniversitario(evento1);
        EventoUniversitario copia2 = new EventoUniversitario(evento2);
        evento1.mostrarDatos();
        evento2.mostrarDatos();
        copia1.mostrarDatos();
        copia2.mostrarDatos();
        System.out.println("Cantidad de eventos " + EventoUniversitario.getCantidadEventos());

        //incribrir estudiantes
        Estudiante e1 = new Estudiante("1111", "juan Perez");
        Estudiante e2 = new Estudiante("1222", "Ana Gomez");
        Estudiante e3 = new Estudiante("133", "Maria Garcia");
        //crear un evento
        EventoUniversitario evento3 = new EventoUniversitario("133", "Consulta de matematica", 20000, false);
        //crear sala
        Sala sala1 = new Sala(1, "Aula LISUN");
        //asignar sala al evetno
        evento3.asignarSala(sala1);
        //crear atividad del mismo evento
        Actividad actividad1 = evento3.crearActividad(1111, "Taller de matematicas", 10);
        actividad1.Inscribir(e1);
        actividad1.Inscribir(e2);
        actividad1.Inscribir(e3);
        //mostrar datos
        evento3.mostrarDatos();


    }
}
