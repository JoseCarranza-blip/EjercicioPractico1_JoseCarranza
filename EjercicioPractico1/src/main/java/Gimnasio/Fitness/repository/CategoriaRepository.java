package Gimnasio.Fitness.repository;

import Gimnasio.Fitness.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
