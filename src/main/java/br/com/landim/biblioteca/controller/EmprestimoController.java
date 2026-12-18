package br.com.landim.biblioteca.controller;
import br.com.landim.biblioteca.model.Emprestimo;
import br.com.landim.biblioteca.repository.EmprestimoRepository;
import br.com.landim.biblioteca.service.EmprestimoService;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Map;
@RestController @RequestMapping("/api/emprestimos") @CrossOrigin
public class EmprestimoController {
  private final EmprestimoRepository repo; private final EmprestimoService service;
  public EmprestimoController(EmprestimoRepository r,EmprestimoService s){repo=r;service=s;}
  @GetMapping public List<Emprestimo> listar(){ return repo.findAll(); }
  @PostMapping public Emprestimo emprestar(@RequestBody Map<String,Integer> body){
    return service.emprestar(body.get("idAluno"),body.get("idItem"),body.getOrDefault("dias",7)); }
  @PostMapping("/{id}/devolver") public Emprestimo devolver(@PathVariable Integer id){ return service.devolver(id); }
}
