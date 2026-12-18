package br.com.landim.biblioteca.repository;
import br.com.landim.biblioteca.model.Acervo;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AcervoRepository extends JpaRepository<Acervo,Integer> {
  java.util.List<Acervo> findByTituloContainingIgnoreCaseOrAutorEditoraContainingIgnoreCase(String titulo,String autor);
}
