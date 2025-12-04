package org.example.proyectoReservaa.actions;

import org.example.proyectoReservaa.model.reservas.EstadoReserva;
import org.example.proyectoReservaa.model.reservas.Reserva;
import org.openxava.actions.ViewBaseAction;
import org.openxava.jpa.XPersistence;

import javax.persistence.NoResultException;

public abstract class AbstractReservaAction extends ViewBaseAction {

    protected Reserva cargarReservaActual() {
        Object id = getView().getValue("id");
        if (id == null) return null;
        return XPersistence.getManager().find(Reserva.class, id);
    }

    protected EstadoReserva obtenerEstado(String nombreEstado) {
        try {
            return XPersistence.getManager()
                .createQuery("from EstadoReserva e where upper(e.nombreEstado) = :nombre", EstadoReserva.class)
                .setParameter("nombre", nombreEstado.toUpperCase())
                .setMaxResults(1)
                .getSingleResult();
        } catch (NoResultException ex) {
            throw new IllegalStateException("Configure el estado '" + nombreEstado + "' en EstadoReserva.");
        }
    }

    protected void refrescarVista(Reserva reserva) {
        if (reserva != null) {
            XPersistence.getManager().flush();
            getView().refresh();
        }
    }
}
