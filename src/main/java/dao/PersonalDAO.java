package dao;

import model.Personal;
import jakarta.persistence.*;
import java.util.List;

public class PersonalDAO extends GenericDAO<Personal> {

    public PersonalDAO() {
        super(Personal.class);
    }

    // Buscar personal por CREF
    public Personal buscarPorCref(String cref) {
        EntityManager em = getEntityManager();
        Personal personal = null;
        try {
            TypedQuery<Personal> query = em.createQuery(
                    "SELECT p FROM Personal p WHERE p.cref = :cref", Personal.class);
            query.setParameter("cref", cref);
            List<Personal> resultados = query.getResultList();
            if (!resultados.isEmpty()) {
                personal = resultados.get(0);
            }
        } catch (Exception e) {
            System.err.println("Erro ao buscar personal por CREF: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return personal;
    }

    // Buscar personais por especialidade
    public List<Personal> buscarPorEspecialidade(String especialidade) {
        EntityManager em = getEntityManager();
        List<Personal> personais = null;
        try {
            TypedQuery<Personal> query = em.createQuery(
                    "SELECT p FROM Personal p WHERE LOWER(p.especialidade) LIKE LOWER(:especialidade)",
                    Personal.class);
            query.setParameter("especialidade", "%" + especialidade + "%");
            personais = query.getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar personais por especialidade: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
        return personais;
    }
}