package model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "exercicio_treino")
public class ExercicioTreino implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "treino_id", nullable = false)
    private Treino treino;

    @ManyToOne
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    @Column(nullable = false)
    private Integer series;

    @Column(nullable = false)
    private Integer repeticoes;

    @Column(name = "descanso_segundos")
    private Integer descansoSegundos;

    @Column(length = 500)
    private String observacoes;

    // Construtores
    public ExercicioTreino() {}

    public ExercicioTreino(Treino treino, Exercicio exercicio, Integer series,
                           Integer repeticoes, Integer descansoSegundos) {
        this.treino = treino;
        this.exercicio = exercicio;
        this.series = series;
        this.repeticoes = repeticoes;
        this.descansoSegundos = descansoSegundos;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Treino getTreino() {
        return treino;
    }

    public void setTreino(Treino treino) {
        this.treino = treino;
    }

    public Exercicio getExercicio() {
        return exercicio;
    }

    public void setExercicio(Exercicio exercicio) {
        this.exercicio = exercicio;
    }

    public Integer getSeries() {
        return series;
    }

    public void setSeries(Integer series) {
        this.series = series;
    }

    public Integer getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(Integer repeticoes) {
        this.repeticoes = repeticoes;
    }

    public Integer getDescansoSegundos() {
        return descansoSegundos;
    }

    public void setDescansoSegundos(Integer descansoSegundos) {
        this.descansoSegundos = descansoSegundos;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    @Override
    public String toString() {
        return "ExercicioTreino{" +
                "id=" + id +
                ", exercicio=" + (exercicio != null ? exercicio.getNome() : "null") +
                ", series=" + series +
                ", repeticoes=" + repeticoes +
                ", descansoSegundos=" + descansoSegundos +
                '}';
    }
}