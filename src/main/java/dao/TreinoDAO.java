package dao;

import model.Treino;
import jakarta.persistence.*;
import java.util.List;

public class TreinoDAO extends GenericDAO<Treino> {

    public TreinoDAO() {
        super(Treino.class);
    }

    // Buscar treinos por aluno
    public List<Treino> buscarPorAluno(Long alunoId) {
        EntityManager em = getEntityManager();
        List<Treino> treinos = null;
        try {
            TypedQuery<Treino> query = em.createQuery(
                    "SELECT t FROM Treino t WHERE t.aluno.id = :alunoId", Treino.class);
            query.setParameter("alunoId", alunoId);
            treinos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar treinos do aluno: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return treinos;
    }

    // Buscar treinos por personal
    public List<Treino> buscarPorPersonal(Long personalId) {
        EntityManager em = getEntityManager();
        List<Treino> treinos = null;
        try {
            TypedQuery<Treino> query = em.createQuery(
                    "SELECT t FROM Treino t WHERE t.personal.id = :personalId", Treino.class);
            query.setParameter("personalId", personalId);
            treinos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar treinos do personal: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return treinos;
    }

    // Buscar treinos ativos (sem data fim)
    public List<Treino> buscarAtivos() {
        EntityManager em = getEntityManager();
        List<Treino> treinos = null;
        try {
            TypedQuery<Treino> query = em.createQuery(
                    "SELECT t FROM Treino t WHERE t.dataFim IS NULL", Treino.class);
            treinos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar treinos ativos: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return treinos;
    }
}