package br.com.landim.biblioteca.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="emprestimos")
public class Emprestimo {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Integer idEmprestimo;
  @ManyToOne(optional=false) @JoinColumn(name="id_aluno")
  private Aluno aluno;
  @ManyToOne(optional=false) @JoinColumn(name="id_item")
  private Acervo item;
  
  private LocalDate dataEmprestimo;
  
  private LocalDate dataDevolucaoPrevista;
  
  private LocalDate dataDevolucaoReal;
  @Enumerated(EnumType.STRING)
  private StatusEmprestimo statusEmprestimo;

  public Integer getIdEmprestimo() { return idEmprestimo; }
  public void setIdEmprestimo(Integer idEmprestimo) { this.idEmprestimo = idEmprestimo; }
  public Aluno getAluno() { return aluno; }
  public void setAluno(Aluno aluno) { this.aluno = aluno; }
  public Acervo getItem() { return item; }
  public void setItem(Acervo item) { this.item = item; }
  public LocalDate getDataEmprestimo() { return dataEmprestimo; }
  public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
  public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
  public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) { this.dataDevolucaoPrevista = dataDevolucaoPrevista; }
  public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
  public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) { this.dataDevolucaoReal = dataDevolucaoReal; }
  public StatusEmprestimo getStatusEmprestimo() { return statusEmprestimo; }
  public void setStatusEmprestimo(StatusEmprestimo statusEmprestimo) { this.statusEmprestimo = statusEmprestimo; }
}
