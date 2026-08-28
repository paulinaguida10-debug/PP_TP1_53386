import java.util.List;
import java.util.ArrayList;

public class EventoUniversitario {
    private final String id;
    private String titulo;
    private double costoBase;
    private boolean gratuito;
    private Sala sala;
    private List<Actividad> actividades = new ArrayList<>();



    private static int cantidadEventos;

    public EventoUniversitario (String id1, String titulo1, double costoBase1, boolean gratuito1){
        this.titulo = titulo1;
        this.costoBase = costoBase1;
        this.gratuito = gratuito1;
        this.id = id1;
        cantidadEventos++;
    }
    public EventoUniversitario (EventoUniversitario otro){
        id = otro.id;
        titulo = otro.titulo;
        costoBase = otro.costoBase;
        gratuito = otro.gratuito;
        cantidadEventos++;
    }

    public static int getCantidadEventos() {
        return cantidadEventos;
    }
    public void mostrarDatos (){
        System.out.println("ID:"+id);
        System.out.println("Titulo:"+titulo);
        System.out.println("Costo base:"+ costoBase);
        System.out.println("¿Es gratuito?"+gratuito);
        System.out.println("Cantidad de eventos:"+cantidadEventos);
        for (Actividad a : actividades){
            a.mostrarInscripciones();
        }
    }
    public double calcularCostoEstimado (){
        if (gratuito == true){
            return 0;
        } else{
            return costoBase * 1.21;
        }
    }
    public void asignarSala (Sala sala1){
        this.sala = sala1;

    }
    public Actividad crearActividad (int id, String titulo, int cupo){
        Actividad nuevaActividad = new Actividad(id, titulo, cupo);
        actividades.add(nuevaActividad);
        System.out.println("ACTIVIDAD: ID: " + id + " Titulo: "+ titulo + " Cupo: " + cupo);
        return nuevaActividad;
    }


}
