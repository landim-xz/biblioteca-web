package br.com.landim.biblioteca.repository;
import br.com.landim.biblioteca.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AlunoRepository extends JpaRepository<Aluno,Integer> {
  java.util.List<Aluno> findByNomeContainingIgnoreCase(String nome);
}
