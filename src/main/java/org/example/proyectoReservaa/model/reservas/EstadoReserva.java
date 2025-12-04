package org.example.proyectoReservaa.model.reservas;

import lombok.Getter;
import lombok.Setter;
import org.example.proyectoReservaa.model.BaseEntity;

import javax.persistence.Entity;

@Entity
@Setter
@Getter
public class EstadoReserva extends BaseEntity {

    public static final String PENDIENTE = "PENDIENTE";
    public static final String CONFIRMADA = "CONFIRMADA";
    public static final String CANCELADA = "CANCELADA";
    public static final String EXPIRADA = "EXPIRADA";
    public static final String ASISTIDA = "ASISTIDA";
    public static final String NO_ASISTIDA = "NO_ASISTIDA";

    // PendientePago, Confirmada, Expirada, Cancelada, Asistida
    private String nombreEstado;
    private String descripcion;

    public boolean nombreEs(String nombre) {
        return nombreEstado != null && nombreEstado.equalsIgnoreCase(nombre);
    }
}
