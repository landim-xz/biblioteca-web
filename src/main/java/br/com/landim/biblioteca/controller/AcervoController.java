package br.com.landim.biblioteca.controller;
import br.com.landim.biblioteca.model.Acervo;
import br.com.landim.biblioteca.repository.AcervoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/acervo") @CrossOrigin
public class AcervoController {
  private final AcervoRepository repo; public AcervoController(AcervoRepository r){repo=r;}
  @GetMapping public List<Acervo> listar(@RequestParam(required=false) String busca){
    return busca==null||busca.isBlank()?repo.findAll():repo.findByTituloContainingIgnoreCaseOrAutorEditoraContainingIgnoreCase(busca,busca);
  }
  @GetMapping("/{id}") public Acervo buscar(@PathVariable Integer id){ return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Registro não encontrado")); }
  @PostMapping public Acervo criar(@RequestBody Acervo obj){ return repo.save(obj); }
  @PutMapping("/{id}") public Acervo atualizar(@PathVariable Integer id,@RequestBody Acervo obj){ obj.setIdItem(id); return repo.save(obj); }
  @DeleteMapping("/{id}") public void excluir(@PathVariable Integer id){ repo.deleteById(id); }
}
