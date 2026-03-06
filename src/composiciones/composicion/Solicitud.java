package composiciones.composicion;

import java.time.LocalDate;

public class Solicitud {
   private String nombreDelInterprete;
   private LocalDate fechaDeSolicitud;
   private LocalDate fechaDeAutorizacion;
   private String compañia;

    public Solicitud(LocalDate fechaDeAutorizacion, String nombreDelInterprete, LocalDate fechaDeSolicitud, String compañia) {
        this.fechaDeAutorizacion = fechaDeAutorizacion;
        this.nombreDelInterprete = nombreDelInterprete;
        this.fechaDeSolicitud = fechaDeSolicitud;
        this.compañia = compañia;
    }

    public String getNombreDelInterprete() {
        return nombreDelInterprete;
    }

    public void setNombreDelInterprete(String nombreDelInterprete) {
        this.nombreDelInterprete = nombreDelInterprete;
    }

    public LocalDate getFechaDeSolicitud() {
        return fechaDeSolicitud;
    }

    public LocalDate getFechaDeAutorizacion() {
        return fechaDeAutorizacion;
    }

    public void setFechaDeAutorizacion(LocalDate fechaDeAutorizacion) {
        this.fechaDeAutorizacion = fechaDeAutorizacion;
    }

    public String getCompañia() {
        return compañia;
    }

    public void setCompañia(String compañia) {
        this.compañia = compañia;
    }

    @Override
    public String toString() {
        return "Solicitud{" +
                "nombreDelInterprete='" + nombreDelInterprete + '\'' +
                ", fechaDeSolicitud=" + fechaDeSolicitud +
                ", fechaDeAutorizacion=" + fechaDeAutorizacion +
                ", compañia='" + compañia + '\'' +
                '}';
    }
}
