package service;

import dao.PersonalDAO;
import model.Personal;
import java.util.List;

public class PersonalService {

    private PersonalDAO personalDAO;

    public PersonalService() {
        this.personalDAO = new PersonalDAO();
    }

    public void criarPersonal(Personal personal) {
        if (personal.getNome() == null || personal.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (personal.getCref() == null || personal.getCref().trim().isEmpty()) {
            throw new IllegalArgumentException("CREF é obrigatório");
        }
        personalDAO.criar(personal);
    }

    public Personal buscarPersonalPorId(Long id) {
        return personalDAO.buscarPorId(id);
    }

    public List<Personal> listarTodosPersonais() {
        return personalDAO.listarTodos();
    }

    public void atualizarPersonal(Personal personal) {
        personalDAO.atualizar(personal);
    }

    public void deletarPersonal(Long id) {
        personalDAO.deletar(id);
    }
}