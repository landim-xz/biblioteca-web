package br.com.landim.biblioteca.controller;
import br.com.landim.biblioteca.model.Aluno;
import br.com.landim.biblioteca.repository.AlunoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/alunos") @CrossOrigin
public class AlunoController {
  private final AlunoRepository repo; public AlunoController(AlunoRepository r){repo=r;}
  @GetMapping public List<Aluno> listar(@RequestParam(required=false) String busca){
    return busca==null||busca.isBlank()?repo.findAll():repo.findByNomeContainingIgnoreCase(busca);
  }
  @GetMapping("/{id}") public Aluno buscar(@PathVariable Integer id){ return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Registro não encontrado")); }
  @PostMapping public Aluno criar(@RequestBody Aluno obj){ return repo.save(obj); }
  @PutMapping("/{id}") public Aluno atualizar(@PathVariable Integer id,@RequestBody Aluno obj){ obj.setIdAluno(id); return repo.save(obj); }
  @DeleteMapping("/{id}") public void excluir(@PathVariable Integer id){ repo.deleteById(id); }
}
