package dao;

import model.Plano;
import jakarta.persistence.*;
import java.util.List;

public class PlanoDAO extends GenericDAO<Plano> {

    public PlanoDAO() {
        super(Plano.class);
    }

    // Buscar planos ativos
    public List<Plano> buscarAtivos() {
        EntityManager em = getEntityManager();
        List<Plano> planos = null;
        try {
            TypedQuery<Plano> query = em.createQuery(
                    "SELECT p FROM Plano p WHERE p.ativo = true", Plano.class);
            planos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar planos ativos: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return planos;
    }

    // Buscar planos por faixa de preço
    public List<Plano> buscarPorFaixaPreco(Double valorMin, Double valorMax) {
        EntityManager em = getEntityManager();
        List<Plano> planos = null;
        try {
            TypedQuery<Plano> query = em.createQuery(
                    "SELECT p FROM Plano p WHERE p.valorMensal BETWEEN :min AND :max", Plano.class);
            query.setParameter("min", valorMin);
            query.setParameter("max", valorMax);
            planos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar planos por faixa de preço: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return planos;
    }
}