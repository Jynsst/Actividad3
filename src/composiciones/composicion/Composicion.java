package composiciones.composicion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Composicion {
    private String nombre;
    private float duracionDeLaPistaEnMySegundos;
    private String genero;
    private LocalDate fechaDeRegistro;
    private LocalDate fechaDeEstreno;
    private List<Solicitud> solicitudes;

    public Composicion(float duracionDeLaPistaEnMySegundos, String nombre, String genero, LocalDate fechaDeRegistro, LocalDate fechaDeEstreno) {
        this.duracionDeLaPistaEnMySegundos = duracionDeLaPistaEnMySegundos;
        this.nombre = nombre;
        this.genero = genero;
        this.fechaDeRegistro = fechaDeRegistro;
        this.fechaDeEstreno = fechaDeEstreno;
        this.solicitudes=new ArrayList<Solicitud>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getDuracionDeLaPistaEnMySegundos() {
        return duracionDeLaPistaEnMySegundos;
    }

    public LocalDate getFechaDeRegistro() {
        return fechaDeRegistro;
    }

    public String getGenero() {
        return genero;
    }

    public LocalDate getFechaDeEstreno() {
        return fechaDeEstreno;
    }

    public void setFechaDeEstreno(LocalDate fechaDeEstreno) {
        this.fechaDeEstreno = fechaDeEstreno;
    }

    public String getNombresInterpretes() {
      String nombres="Nombres:{";
        for (Solicitud solicitud1:this.solicitudes){
            nombres=nombres+solicitud1.getNombreDelInterprete()+", ";

        }

        return nombres+"}";
    }

    public void addSolicitud(Solicitud solicitud) {
        this.solicitudes.add(solicitud);
    }

    public void deleteSolicitud(String nombreInterprete){
        for (Solicitud solicitud1:this.solicitudes) {
         if (solicitud1.getNombreDelInterprete().equals(nombreInterprete)){
             this.solicitudes.remove(solicitud1);
             break;

         }
        }
        }

    @Override
    public String toString() {
        return "Composicion{" +
                "nombre='" + nombre + '\'' +
                ", duracionDeLaPistaEnMySegundos=" + duracionDeLaPistaEnMySegundos +
                ", genero='" + genero + '\'' +
                ", fechaDeRegistro=" + fechaDeRegistro +
                ", fechaDeEstreno=" + fechaDeEstreno +
                getNombresInterpretes()+
                '}';
    }
}

