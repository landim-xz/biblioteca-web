package br.com.landim.biblioteca.controller;

import br.com.landim.biblioteca.model.Ocorrencia;
import br.com.landim.biblioteca.model.StatusPagamento;
import br.com.landim.biblioteca.repository.EmprestimoRepository;
import br.com.landim.biblioteca.repository.OcorrenciaRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ocorrencias")
@CrossOrigin
public class OcorrenciaController {

  private final OcorrenciaRepository repo;
  private final EmprestimoRepository emprestimos;

  public OcorrenciaController(OcorrenciaRepository repo, EmprestimoRepository emprestimos) {
    this.repo = repo;
    this.emprestimos = emprestimos;
  }

  @GetMapping
  public List<Ocorrencia> listar() {
    return repo.findAll();
  }

  /** Registra ocorrência manual (dano, perda etc.) ligada a um empréstimo. */
  @PostMapping
  public Ocorrencia criar(@RequestBody Map<String, Object> body) {
    Integer idEmprestimo = Integer.valueOf(body.get("idEmprestimo").toString());
    Ocorrencia o = new Ocorrencia();
    o.setEmprestimo(emprestimos.findById(idEmprestimo)
        .orElseThrow(() -> new IllegalArgumentException("Empréstimo não encontrado")));
    o.setTipo(br.com.landim.biblioteca.model.TipoOcorrencia.valueOf(body.get("tipo").toString()));
    o.setDescricao(body.getOrDefault("descricao", "").toString());
    o.setValorMulta(Double.valueOf(body.getOrDefault("valorMulta", "0").toString()));
    o.setStatusPagamento(StatusPagamento.PENDENTE);
    o.setDataRegistro(LocalDate.now());
    return repo.save(o);
  }

  /** Marca a multa como paga ou isenta. */
  @PatchMapping("/{id}/pagamento")
  public Ocorrencia atualizarPagamento(@PathVariable Integer id,
                                       @RequestBody Map<String, String> body) {
    Ocorrencia o = repo.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Ocorrência não encontrada"));
    o.setStatusPagamento(StatusPagamento.valueOf(body.get("statusPagamento")));
    return repo.save(o);
  }

  @DeleteMapping("/{id}")
  public void excluir(@PathVariable Integer id) {
    repo.deleteById(id);
  }
}
