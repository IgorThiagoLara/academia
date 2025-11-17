package dao;

import model.Pagamento;
import jakarta.persistence.*;
import java.util.List;

public class PagamentoDAO extends GenericDAO<Pagamento> {

    public PagamentoDAO() {
        super(Pagamento.class);
    }

    // Buscar pagamentos por aluno
    public List<Pagamento> buscarPorAluno(Long alunoId) {
        EntityManager em = getEntityManager();
        List<Pagamento> pagamentos = null;
        try {
            TypedQuery<Pagamento> query = em.createQuery(
                    "SELECT p FROM Pagamento p WHERE p.aluno.id = :alunoId ORDER BY p.dataVencimento DESC",
                    Pagamento.class);
            query.setParameter("alunoId", alunoId);
            pagamentos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar pagamentos do aluno: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return pagamentos;
    }

    // Buscar pagamentos pendentes
    public List<Pagamento> buscarPendentes() {
        EntityManager em = getEntityManager();
        List<Pagamento> pagamentos = null;
        try {
            TypedQuery<Pagamento> query = em.createQuery(
                    "SELECT p FROM Pagamento p WHERE p.status = 'PENDENTE'", Pagamento.class);
            pagamentos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar pagamentos pendentes: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return pagamentos;
    }

    // Buscar pagamentos atrasados
    public List<Pagamento> buscarAtrasados() {
        EntityManager em = getEntityManager();
        List<Pagamento> pagamentos = null;
        try {
            TypedQuery<Pagamento> query = em.createQuery(
                    "SELECT p FROM Pagamento p WHERE p.status = 'PENDENTE' " +
                            "AND p.dataVencimento < CURRENT_DATE", Pagamento.class);
            pagamentos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar pagamentos atrasados: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return pagamentos;
    }

    // Buscar pagamentos por status
    public List<Pagamento> buscarPorStatus(String status) {
        EntityManager em = getEntityManager();
        List<Pagamento> pagamentos = null;
        try {
            TypedQuery<Pagamento> query = em.createQuery(
                    "SELECT p FROM Pagamento p WHERE p.status = :status", Pagamento.class);
            query.setParameter("status", status);
            pagamentos = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar pagamentos por status: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return pagamentos;
    }
}