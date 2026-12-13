package cl.appescuelamarcelapaz.backend_reservas.repository;

import cl.appescuelamarcelapaz.backend_reservas.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}