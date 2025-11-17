package model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "treinos")
public class Treino implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "aluno_id", nullable = false)
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "personal_id", nullable = false)
    private Personal personal;

    @Column(nullable = false, length = 100)
    private String nome; // Ex: "Treino A - Peito e Tríceps"

    @Column(nullable = false, length = 100)
    private String objetivo; // Ex: "Hipertrofia", "Emagrecimento", "Condicionamento"

    @Temporal(TemporalType.DATE)
    @Column(name = "data_inicio", nullable = false)
    private Date dataInicio;

    @Temporal(TemporalType.DATE)
    @Column(name = "data_fim")
    private Date dataFim;

    @Column(length = 1000)
    private String observacoes;

    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL)
    private List<ExercicioTreino> exercicios = new ArrayList<>();

    // Construtores
    public Treino() {
        this.dataInicio = new Date();
    }

    public Treino(Aluno aluno, Personal personal, String nome, String objetivo) {
        this.aluno = aluno;
        this.personal = personal;
        this.nome = nome;
        this.objetivo = objetivo;
        this.dataInicio = new Date();
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFim() {
        return dataFim;
    }

    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public List<ExercicioTreino> getExercicios() {
        return exercicios;
    }

    public void setExercicios(List<ExercicioTreino> exercicios) {
        this.exercicios = exercicios;
    }

    @Override
    public String toString() {
        return "Treino{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", aluno=" + (aluno != null ? aluno.getNome() : "null") +
                ", personal=" + (personal != null ? personal.getNome() : "null") +
                ", objetivo='" + objetivo + '\'' +
                ", dataInicio=" + dataInicio +
                '}';
    }
}