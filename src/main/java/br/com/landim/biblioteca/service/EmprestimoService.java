package br.com.landim.biblioteca.service;
import br.com.landim.biblioteca.model.*;
import br.com.landim.biblioteca.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
@Service
public class EmprestimoService {
  private final AlunoRepository alunos; private final AcervoRepository acervo;
  private final EmprestimoRepository emprestimos; private final OcorrenciaRepository ocorrencias;
  public EmprestimoService(AlunoRepository a,AcervoRepository ac,EmprestimoRepository e,OcorrenciaRepository o){alunos=a;acervo=ac;emprestimos=e;ocorrencias=o;}
  @Transactional public Emprestimo emprestar(Integer idAluno,Integer idItem,int dias){
    Aluno aluno=alunos.findById(idAluno).orElseThrow(()->new IllegalArgumentException("Aluno não encontrado"));
    Acervo item=acervo.findById(idItem).orElseThrow(()->new IllegalArgumentException("Item não encontrado"));
    int disp=item.getQuantidadeDisponivel()==null?0:item.getQuantidadeDisponivel();
    if(disp<=0) throw new IllegalStateException("Sem exemplares disponíveis");
    item.setQuantidadeDisponivel(disp-1); acervo.save(item);
    Emprestimo e=new Emprestimo(); e.setAluno(aluno); e.setItem(item);
    e.setDataEmprestimo(LocalDate.now()); e.setDataDevolucaoPrevista(LocalDate.now().plusDays(dias<=0?7:dias));
    e.setStatusEmprestimo(StatusEmprestimo.ATIVO); return emprestimos.save(e);
  }
  @Transactional public Emprestimo devolver(Integer id){
    Emprestimo e=emprestimos.findById(id).orElseThrow(()->new IllegalArgumentException("Empréstimo não encontrado"));
    if(e.getStatusEmprestimo()==StatusEmprestimo.DEVOLVIDO) return e;
    e.setDataDevolucaoReal(LocalDate.now()); e.setStatusEmprestimo(StatusEmprestimo.DEVOLVIDO);
    Acervo item=e.getItem(); int disp=item.getQuantidadeDisponivel()==null?0:item.getQuantidadeDisponivel();
    item.setQuantidadeDisponivel(disp+1); acervo.save(item);
    long atraso=ChronoUnit.DAYS.between(e.getDataDevolucaoPrevista(),LocalDate.now());
    if(atraso>0){ Ocorrencia o=new Ocorrencia(); o.setEmprestimo(e); o.setTipo(TipoOcorrencia.ATRASO);
      o.setDescricao("Devolução com "+atraso+" dia(s) de atraso"); o.setValorMulta(atraso*1.0);
      o.setStatusPagamento(StatusPagamento.PENDENTE); o.setDataRegistro(LocalDate.now()); ocorrencias.save(o); }
    return emprestimos.save(e);
  }
}
