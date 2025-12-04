package org.example.proyectoReservaa.model.visitantes;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;

@Entity
@Setter
@Getter
public class VisitanteResponsable extends Visitante {

    private String correo;
    private String telefono;

    public boolean esMayorDeEdad() {
        return getEdadEnAnios() >= 18;
    }

    public void validarMayorDeEdad() {
        if (!esMayorDeEdad()) {
            throw new IllegalStateException("El responsable de la reserva debe ser mayor de edad.");
        }
    }

}
