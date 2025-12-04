package org.example.proyectoReservaa.model.reservas;

import lombok.Getter;
import lombok.Setter;
import org.example.proyectoReservaa.model.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class HistorialEstadoReserva extends BaseEntity {

    private String estadoAnterior;
    private String estadoNuevo;

    @Enumerated(EnumType.STRING)
    private OrigenCambioEstado origen;

    private LocalDateTime fechaCambio;
    private String motivo;
    private boolean reembolsable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reserva", referencedColumnName = "id")
    private Reserva reserva;
}
