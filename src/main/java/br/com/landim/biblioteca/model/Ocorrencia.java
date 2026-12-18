package br.com.landim.biblioteca.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="ocorrencias")
public class Ocorrencia {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Integer idOcorrencia;
  @ManyToOne(optional=false) @JoinColumn(name="id_emprestimo")
  private Emprestimo emprestimo;
  @Enumerated(EnumType.STRING)
  private TipoOcorrencia tipo;
  
  private String descricao;
  
  private Double valorMulta;
  @Enumerated(EnumType.STRING)
  private StatusPagamento statusPagamento;
  
  private LocalDate dataRegistro;

  public Integer getIdOcorrencia() { return idOcorrencia; }
  public void setIdOcorrencia(Integer idOcorrencia) { this.idOcorrencia = idOcorrencia; }
  public Emprestimo getEmprestimo() { return emprestimo; }
  public void setEmprestimo(Emprestimo emprestimo) { this.emprestimo = emprestimo; }
  public TipoOcorrencia getTipo() { return tipo; }
  public void setTipo(TipoOcorrencia tipo) { this.tipo = tipo; }
  public String getDescricao() { return descricao; }
  public void setDescricao(String descricao) { this.descricao = descricao; }
  public Double getValorMulta() { return valorMulta; }
  public void setValorMulta(Double valorMulta) { this.valorMulta = valorMulta; }
  public StatusPagamento getStatusPagamento() { return statusPagamento; }
  public void setStatusPagamento(StatusPagamento statusPagamento) { this.statusPagamento = statusPagamento; }
  public LocalDate getDataRegistro() { return dataRegistro; }
  public void setDataRegistro(LocalDate dataRegistro) { this.dataRegistro = dataRegistro; }
}
