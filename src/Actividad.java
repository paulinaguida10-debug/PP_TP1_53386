import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public  class Actividad {
    private int id;
    private String titulo;
    private int cupoMaximo;
    public static int CUPO_MINIMO = 5;
    private List<Inscripcion> inscripciones = new ArrayList<>();

    public Actividad (int id1, String titulo1, int cupoMaximo1){
        this.id = id1;
        this.titulo = titulo1;
        this.cupoMaximo = cupoMaximo1;

    }
    public Inscripcion Inscribir(Estudiante estudiante){
        Inscripcion nuevaInscripcion = new Inscripcion(LocalDate.now(), "activa", estudiante);
        inscripciones.add(nuevaInscripcion);
        return nuevaInscripcion;
    }
    public void mostrarInscripciones (){
        for (Inscripcion i : inscripciones){
            System.out.println("Estudiante: " + i.getEstudiante().getNombre()+ "Fecha: "+ i.getFecha() + "Estado: "+ i.getEstado() );
        }
    }
    public final void mostrarIdentificacion (){

    }

}
