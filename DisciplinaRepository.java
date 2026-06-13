package br.edu.ifpb.deb.DWEB.repository;

import br.edu.ifpb.deb.DWEB.model.entity.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    Optional<Disciplina> findByCodigo(int codigo);
}