package br.com.landim.biblioteca.repository;
import br.com.landim.biblioteca.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EmprestimoRepository extends JpaRepository<Emprestimo,Integer> {
}
