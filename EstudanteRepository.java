package br.edu.ifpb.deb.DWEB.repository;

import br.edu.ifpb.deb.DWEB.model.entity.Estudante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstudanteRepository extends JpaRepository<Estudante, Long> {
    Optional<Estudante> findByMatricula(int matricula);
}