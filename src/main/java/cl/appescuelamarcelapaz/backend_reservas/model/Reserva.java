package cl.appescuelamarcelapaz.backend_reservas.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String espacioNombre;
    private String solicitanteId;
    private String rolSolicitante;
    private String actividad;
    private String cursoGrupo;
    private int cantidadParticipantes;
    private String observaciones;
    private LocalDate fecha;
    private String horaInicio;
    private String horaFin;
    private LocalDateTime fechaCreacion;

    @Enumerated(EnumType.STRING)
    private cl.appescuelamarcelapaz.backend_reservas.model.EstadoReserva estado;

    private String justificacionRechazo;
    private String archivoUri;
    private String archivoNombre;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEspacioNombre() { return espacioNombre; }
    public void setEspacioNombre(String espacioNombre) { this.espacioNombre = espacioNombre; }
    public String getSolicitanteId() { return solicitanteId; }
    public void setSolicitanteId(String solicitanteId) { this.solicitanteId = solicitanteId; }
    public String getRolSolicitante() { return rolSolicitante; }
    public void setRolSolicitante(String rolSolicitante) { this.rolSolicitante = rolSolicitante; }
    public String getActividad() { return actividad; }
    public void setActividad(String actividad) { this.actividad = actividad; }
    public String getCursoGrupo() { return cursoGrupo; }
    public void setCursoGrupo(String cursoGrupo) { this.cursoGrupo = cursoGrupo; }
    public int getCantidadParticipantes() { return cantidadParticipantes; }
    public void setCantidadParticipantes(int cantidadParticipantes) { this.cantidadParticipantes = cantidadParticipantes; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public String getHoraFin() { return horaFin; }
    public void setHoraFin(String horaFin) { this.horaFin = horaFin; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public EstadoReserva getEstado() { return estado; }
    public void setEstado(EstadoReserva estado) { this.estado = estado; }
    public String getJustificacionRechazo() { return justificacionRechazo; }
    public void setJustificacionRechazo(String justificacionRechazo) { this.justificacionRechazo = justificacionRechazo; }
    public String getArchivoUri() { return archivoUri; }
    public void setArchivoUri(String archivoUri) { this.archivoUri = archivoUri; }
    public String getArchivoNombre() { return archivoNombre; }
    public void setArchivoNombre(String archivoNombre) { this.archivoNombre = archivoNombre; }
}