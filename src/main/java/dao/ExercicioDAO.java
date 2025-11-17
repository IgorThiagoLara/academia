package dao;

import model.Exercicio;
import jakarta.persistence.*;
import java.util.List;

public class ExercicioDAO extends GenericDAO<Exercicio> {

    public ExercicioDAO() {
        super(Exercicio.class);
    }

    // Buscar exercícios por grupo muscular
    public List<Exercicio> buscarPorGrupoMuscular(String grupoMuscular) {
        EntityManager em = getEntityManager();
        List<Exercicio> exercicios = null;
        try {
            TypedQuery<Exercicio> query = em.createQuery(
                    "SELECT e FROM Exercicio e WHERE LOWER(e.grupoMuscular) LIKE LOWER(:grupo)",
                    Exercicio.class);
            query.setParameter("grupo", "%" + grupoMuscular + "%");
            exercicios = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar exercícios por grupo muscular: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return exercicios;
    }

    // Buscar exercícios por nível de dificuldade
    public List<Exercicio> buscarPorNivel(String nivel) {
        EntityManager em = getEntityManager();
        List<Exercicio> exercicios = null;
        try {
            TypedQuery<Exercicio> query = em.createQuery(
                    "SELECT e FROM Exercicio e WHERE e.nivelDificuldade = :nivel",
                    Exercicio.class);
            query.setParameter("nivel", nivel);
            exercicios = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar exercícios por nível: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return exercicios;
    }
}