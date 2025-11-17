package service;

import dao.TreinoDAO;
import dao.AlunoDAO;
import dao.PersonalDAO;
import dao.ExercicioTreinoDAO;
import model.Treino;
import model.Aluno;
import model.Personal;
import model.ExercicioTreino;
import java.util.Date;
import java.util.List;

/**
 * Camada de Negócio - TreinoService
 * Contém as regras de negócio relacionadas aos Treinos
 */
public class TreinoService {

    private TreinoDAO treinoDAO;
    private AlunoDAO alunoDAO;
    private PersonalDAO personalDAO;
    private ExercicioTreinoDAO exercicioTreinoDAO;

    public TreinoService() {
        this.treinoDAO = new TreinoDAO();
        this.alunoDAO = new AlunoDAO();
        this.personalDAO = new PersonalDAO();
        this.exercicioTreinoDAO = new ExercicioTreinoDAO();
    }

    // Criar novo treino
    public void criarTreino(Treino treino) {
        // Validações de negócio
        if (treino.getAluno() == null) {
            throw new IllegalArgumentException("Aluno é obrigatório");
        }

        if (treino.getPersonal() == null) {
            throw new IllegalArgumentException("Personal trainer é obrigatório");
        }

        if (treino.getNome() == null || treino.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do treino é obrigatório");
        }

        if (treino.getObjetivo() == null || treino.getObjetivo().trim().isEmpty()) {
            throw new IllegalArgumentException("Objetivo do treino é obrigatório");
        }

        // Verificar se aluno existe
        Aluno aluno = alunoDAO.buscarPorId(treino.getAluno().getId());
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }

        // Verificar se personal existe
        Personal personal = personalDAO.buscarPorId(treino.getPersonal().getId());
        if (personal == null) {
            throw new IllegalArgumentException("Personal não encontrado");
        }

        treinoDAO.criar(treino);
    }

    // Buscar treino por ID
    public Treino buscarTreinoPorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return treinoDAO.buscarPorId(id);
    }

    // Listar todos os treinos
    public List<Treino> listarTodosTreinos() {
        return treinoDAO.listarTodos();
    }

    // Listar treinos de um aluno
    public List<Treino> listarTreinosDoAluno(Long alunoId) {
        if (alunoId == null || alunoId <= 0) {
            throw new IllegalArgumentException("ID do aluno inválido");
        }
        return treinoDAO.buscarPorAluno(alunoId);
    }

    // Listar treinos de um personal
    public List<Treino> listarTreinosDoPersonal(Long personalId) {
        if (personalId == null || personalId <= 0) {
            throw new IllegalArgumentException("ID do personal inválido");
        }
        return treinoDAO.buscarPorPersonal(personalId);
    }

    // Listar treinos ativos
    public List<Treino> listarTreinosAtivos() {
        return treinoDAO.buscarAtivos();
    }

    // Atualizar treino
    public void atualizarTreino(Treino treino) {
        if (treino.getId() == null) {
            throw new IllegalArgumentException("ID do treino não pode ser nulo");
        }

        Treino treinoExistente = treinoDAO.buscarPorId(treino.getId());
        if (treinoExistente == null) {
            throw new IllegalArgumentException("Treino não encontrado");
        }

        treinoDAO.atualizar(treino);
    }

    // Finalizar treino (definir data fim)
    public void finalizarTreino(Long treinoId) {
        Treino treino = treinoDAO.buscarPorId(treinoId);
        if (treino == null) {
            throw new IllegalArgumentException("Treino não encontrado");
        }

        if (treino.getDataFim() != null) {
            throw new IllegalStateException("Treino já foi finalizado");
        }

        treino.setDataFim(new Date());
        treinoDAO.atualizar(treino);
    }

    // Adicionar exercício ao treino
    public void adicionarExercicioAoTreino(ExercicioTreino exercicioTreino) {
        if (exercicioTreino.getTreino() == null) {
            throw new IllegalArgumentException("Treino é obrigatório");
        }

        if (exercicioTreino.getExercicio() == null) {
            throw new IllegalArgumentException("Exercício é obrigatório");
        }

        if (exercicioTreino.getSeries() == null || exercicioTreino.getSeries() <= 0) {
            throw new IllegalArgumentException("Número de séries deve ser maior que zero");
        }

        if (exercicioTreino.getRepeticoes() == null || exercicioTreino.getRepeticoes() <= 0) {
            throw new IllegalArgumentException("Número de repetições deve ser maior que zero");
        }

        exercicioTreinoDAO.criar(exercicioTreino);
    }

    // Listar exercícios de um treino
    public List<ExercicioTreino> listarExerciciosDoTreino(Long treinoId) {
        if (treinoId == null || treinoId <= 0) {
            throw new IllegalArgumentException("ID do treino inválido");
        }
        return exercicioTreinoDAO.buscarPorTreino(treinoId);
    }

    // Deletar treino
    public void deletarTreino(Long id) {
        Treino treino = treinoDAO.buscarPorId(id);
        if (treino == null) {
            throw new IllegalArgumentException("Treino não encontrado");
        }

        treinoDAO.deletar(id);
    }

    // Contar total de exercícios no treino
    public int contarExerciciosNoTreino(Long treinoId) {
        List<ExercicioTreino> exercicios = exercicioTreinoDAO.buscarPorTreino(treinoId);
        return exercicios != null ? exercicios.size() : 0;
    }
}