package br.com.landim.biblioteca.repository;
import br.com.landim.biblioteca.model.Ocorrencia;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OcorrenciaRepository extends JpaRepository<Ocorrencia,Integer> {
}
