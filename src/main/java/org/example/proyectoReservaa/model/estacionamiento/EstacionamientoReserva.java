package org.example.proyectoReservaa.model.estacionamiento;

import lombok.Getter;
import lombok.Setter;
import org.example.proyectoReservaa.model.BaseEntity;
import org.example.proyectoReservaa.model.reservas.Reserva;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class EstacionamientoReserva extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private TipoVehiculo tipoVehiculo;
    private int cantidad;

    @Column(precision = 10, scale = 2)
    private BigDecimal tarifaUnitario;

    @Column(precision = 10, scale = 2)
    private BigDecimal total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reserva", referencedColumnName = "id")
    private Reserva reserva;

    public void recalcularTotal() {
        if (tarifaUnitario == null) return;
        this.total = tarifaUnitario.multiply(BigDecimal.valueOf(Math.max(cantidad, 0)));
    }
}
