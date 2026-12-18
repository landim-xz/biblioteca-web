package br.com.landim.biblioteca.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="alunos")
public class Aluno {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Integer idAluno;
  @Column(nullable=false)
  private String nome;
  @Column(nullable=false,unique=true)
  private String matricula;
  
  private String turma;
  
  private String email;
  
  private LocalDate dataCadastro;
  @PrePersist void prePersist(){ if(dataCadastro==null) dataCadastro=LocalDate.now(); }
  public Integer getIdAluno() { return idAluno; }
  public void setIdAluno(Integer idAluno) { this.idAluno = idAluno; }
  public String getNome() { return nome; }
  public void setNome(String nome) { this.nome = nome; }
  public String getMatricula() { return matricula; }
  public void setMatricula(String matricula) { this.matricula = matricula; }
  public String getTurma() { return turma; }
  public void setTurma(String turma) { this.turma = turma; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public LocalDate getDataCadastro() { return dataCadastro; }
  public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }
}
