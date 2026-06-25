package Gimnasio.Fitness.repository;

import Gimnasio.Fitness.domain.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
}
