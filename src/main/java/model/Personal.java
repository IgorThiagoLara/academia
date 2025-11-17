package model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "personais")
public class Personal implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(unique = true, nullable = false, length = 14)
    private String cpf;

    @Column(unique = true, nullable = false, length = 20)
    private String cref; // Registro no Conselho Regional de Educação Física

    @Column(length = 100)
    private String especialidade;

    @Column(length = 20)
    private String telefone;

    @OneToMany(mappedBy = "personal")
    private List<Treino> treinos = new ArrayList<>();

    // Construtores
    public Personal() {}

    public Personal(String nome, String cpf, String cref, String especialidade, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.cref = cref;
        this.especialidade = especialidade;
        this.telefone = telefone;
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCref() {
        return cref;
    }

    public void setCref(String cref) {
        this.cref = cref;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Treino> getTreinos() {
        return treinos;
    }

    public void setTreinos(List<Treino> treinos) {
        this.treinos = treinos;
    }

    @Override
    public String toString() {
        return "Personal{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cref='" + cref + '\'' +
                ", especialidade='" + especialidade + '\'' +
                '}';
    }
}