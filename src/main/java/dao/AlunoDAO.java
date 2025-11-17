package dao;

import model.Aluno;
import jakarta.persistence.*;
import java.util.List;

public class AlunoDAO extends GenericDAO<Aluno> {

    public AlunoDAO() {
        super(Aluno.class);
    }

    // Buscar aluno por CPF
    public Aluno buscarPorCpf(String cpf) {
        EntityManager em = getEntityManager();
        Aluno aluno = null;
        try {
            TypedQuery<Aluno> query = em.createQuery(
                    "SELECT a FROM Aluno a WHERE a.cpf = :cpf", Aluno.class);
            query.setParameter("cpf", cpf);
            List<Aluno> resultados = query.getResultList();
            if (!resultados.isEmpty()) {
                aluno = resultados.get(0);
            }
        } catch (Exception e) {
            System.err.println("Erro ao buscar aluno por CPF: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return aluno;
    }

    // Buscar alunos por nome
    public List<Aluno> buscarPorNome(String nome) {
        EntityManager em = getEntityManager();
        List<Aluno> alunos = null;
        try {
            TypedQuery<Aluno> query = em.createQuery(
                    "SELECT a FROM Aluno a WHERE LOWER(a.nome) LIKE LOWER(:nome)", Aluno.class);
            query.setParameter("nome", "%" + nome + "%");
            alunos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar alunos por nome: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return alunos;
    }

    // Buscar alunos por plano
    public List<Aluno> buscarPorPlano(Long planoId) {
        EntityManager em = getEntityManager();
        List<Aluno> alunos = null;
        try {
            TypedQuery<Aluno> query = em.createQuery(
                    "SELECT a FROM Aluno a WHERE a.plano.id = :planoId", Aluno.class);
            query.setParameter("planoId", planoId);
            alunos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar alunos por plano: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return alunos;
    }
}