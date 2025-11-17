package model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "exercicios")
public class Exercicio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    @Column(length = 500)
    private String descricao;

    @Column(name = "grupo_muscular", nullable = false, length = 50)
    private String grupoMuscular; // Ex: Peito, Costas, Pernas, etc.

    @Column(length = 100)
    private String equipamento; // Ex: Halteres, Barra, Máquina, Peso corporal

    @Column(name = "nivel_dificuldade", length = 20)
    private String nivelDificuldade; // Iniciante, Intermediário, Avançado

    @OneToMany(mappedBy = "exercicio")
    private List<ExercicioTreino> treinos = new ArrayList<>();

    // Construtores
    public Exercicio() {}

    public Exercicio(String nome, String descricao, String grupoMuscular,
                     String equipamento, String nivelDificuldade) {
        this.nome = nome;
        this.descricao = descricao;
        this.grupoMuscular = grupoMuscular;
        this.equipamento = equipamento;
        this.nivelDificuldade = nivelDificuldade;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    public void setGrupoMuscular(String grupoMuscular) {
        this.grupoMuscular = grupoMuscular;
    }

    public String getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(String equipamento) {
        this.equipamento = equipamento;
    }

    public String getNivelDificuldade() {
        return nivelDificuldade;
    }

    public void setNivelDificuldade(String nivelDificuldade) {
        this.nivelDificuldade = nivelDificuldade;
    }

    public List<ExercicioTreino> getTreinos() {
        return treinos;
    }

    public void setTreinos(List<ExercicioTreino> treinos) {
        this.treinos = treinos;
    }

    @Override
    public String toString() {
        return "Exercicio{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", grupoMuscular='" + grupoMuscular + '\'' +
                ", equipamento='" + equipamento + '\'' +
                ", nivelDificuldade='" + nivelDificuldade + '\'' +
                '}';
    }
}