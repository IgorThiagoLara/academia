package dao;

import model.ExercicioTreino;
import jakarta.persistence.*;
import java.util.List;

public class ExercicioTreinoDAO extends GenericDAO<ExercicioTreino> {

    public ExercicioTreinoDAO() {
        super(ExercicioTreino.class);
    }

    // Buscar exercícios de um treino específico
    public List<ExercicioTreino> buscarPorTreino(Long treinoId) {
        EntityManager em = getEntityManager();
        List<ExercicioTreino> exercicioTreinos = null;
        try {
            TypedQuery<ExercicioTreino> query = em.createQuery(
                    "SELECT et FROM ExercicioTreino et WHERE et.treino.id = :treinoId",
                    ExercicioTreino.class);
            query.setParameter("treinoId", treinoId);
            exercicioTreinos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar exercícios do treino: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return exercicioTreinos;
    }

    // Buscar treinos que usam um exercício específico
    public List<ExercicioTreino> buscarPorExercicio(Long exercicioId) {
        EntityManager em = getEntityManager();
        List<ExercicioTreino> exercicioTreinos = null;
        try {
            TypedQuery<ExercicioTreino> query = em.createQuery(
                    "SELECT et FROM ExercicioTreino et WHERE et.exercicio.id = :exercicioId",
                    ExercicioTreino.class);
            query.setParameter("exercicioId", exercicioId);
            exercicioTreinos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar treinos do exercício: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return exercicioTreinos;
    }
}