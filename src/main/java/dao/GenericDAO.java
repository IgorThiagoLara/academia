package dao;

import util.JPAUtil;
import jakarta.persistence.*;
import java.util.List;

public abstract class GenericDAO<T> {

    private final Class<T> entityClass;

    public GenericDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    // CREATE
    public void criar(T entity) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
            System.out.println("Entidade criada com sucesso: " + entity);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Erro ao criar entidade: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // READ (buscar por ID)
    public T buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        T entity = null;
        try {
            entity = em.find(entityClass, id);
            if (entity == null) {
                System.out.println("Entidade não encontrada com ID: " + id);
            }
        } catch (Exception e) {
            System.err.println("Erro ao buscar entidade: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return entity;
    }

    // READ (listar todos)
    public List<T> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        List<T> lista = null;
        try {
            String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
            TypedQuery<T> query = em.createQuery(jpql, entityClass);
            lista = query.getResultList();
            System.out.println("Total de registros encontrados: " + lista.size());
        } catch (Exception e) {
            System.err.println("Erro ao listar entidades: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // UPDATE
    public void atualizar(T entity) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
            System.out.println("Entidade atualizada com sucesso: " + entity);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Erro ao atualizar entidade: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // DELETE
    public void deletar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            T entity = em.find(entityClass, id);
            if (entity != null) {
                em.remove(entity);
                em.getTransaction().commit();
                System.out.println("Entidade deletada com sucesso - ID: " + id);
            } else {
                em.getTransaction().rollback();
                System.out.println("Entidade não encontrada para deletar - ID: " + id);
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Erro ao deletar entidade: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // Método auxiliar para executar queries personalizadas
    protected EntityManager getEntityManager() {
        return JPAUtil.getEntityManager();
    }
}