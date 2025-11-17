package service;

import dao.ExercicioDAO;
import model.Exercicio;
import java.util.List;

public class ExercicioService {

    private ExercicioDAO exercicioDAO;

    public ExercicioService() {
        this.exercicioDAO = new ExercicioDAO();
    }

    public void criarExercicio(Exercicio exercicio) {
        if (exercicio.getNome() == null || exercicio.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (exercicio.getGrupoMuscular() == null || exercicio.getGrupoMuscular().trim().isEmpty()) {
            throw new IllegalArgumentException("Grupo muscular é obrigatório");
        }
        exercicioDAO.criar(exercicio);
    }

    public Exercicio buscarExercicioPorId(Long id) {
        return exercicioDAO.buscarPorId(id);
    }

    public List<Exercicio> listarTodosExercicios() {
        return exercicioDAO.listarTodos();
    }

    public void atualizarExercicio(Exercicio exercicio) {
        exercicioDAO.atualizar(exercicio);
    }

    public void deletarExercicio(Long id) {
        exercicioDAO.deletar(id);
    }

    public List<Exercicio> buscarPorGrupoMuscular(String grupo) {
        return exercicioDAO.buscarPorGrupoMuscular(grupo);
    }
}