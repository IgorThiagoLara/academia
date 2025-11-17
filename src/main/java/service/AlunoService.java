package service;

import dao.AlunoDAO;
import dao.PlanoDAO;
import model.Aluno;
import model.Plano;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Camada de Negócio - AlunoService
 * Contém as regras de negócio relacionadas aos Alunos
 */
public class AlunoService {

    private AlunoDAO alunoDAO;
    private PlanoDAO planoDAO;

    public AlunoService() {
        this.alunoDAO = new AlunoDAO();
        this.planoDAO = new PlanoDAO();
    }

    // Matricular novo aluno
    public void matricularAluno(Aluno aluno) {
        // Validações de negócio
        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do aluno é obrigatório");
        }

        if (aluno.getCpf() == null || !validarCPF(aluno.getCpf())) {
            throw new IllegalArgumentException("CPF inválido");
        }

        // Verificar se CPF já existe
        Aluno alunoExistente = alunoDAO.buscarPorCpf(aluno.getCpf());
        if (alunoExistente != null) {
            throw new IllegalStateException("CPF já cadastrado no sistema");
        }

        if (aluno.getEmail() == null || !validarEmail(aluno.getEmail())) {
            throw new IllegalArgumentException("Email inválido");
        }

        if (aluno.getPlano() == null) {
            throw new IllegalArgumentException("Plano é obrigatório");
        }

        // Verificar se o plano está ativo
        Plano plano = planoDAO.buscarPorId(aluno.getPlano().getId());
        if (plano == null || !plano.getAtivo()) {
            throw new IllegalArgumentException("Plano inválido ou inativo");
        }

        // Verificar idade mínima (16 anos)
        if (!verificarIdadeMinima(aluno.getDataNascimento(), 16)) {
            throw new IllegalArgumentException("Aluno deve ter no mínimo 16 anos");
        }

        alunoDAO.criar(aluno);
    }

    // Buscar aluno por ID
    public Aluno buscarAlunoPorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return alunoDAO.buscarPorId(id);
    }

    // Buscar aluno por CPF
    public Aluno buscarAlunoPorCpf(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório");
        }
        return alunoDAO.buscarPorCpf(cpf);
    }

    // Listar todos os alunos
    public List<Aluno> listarTodosAlunos() {
        return alunoDAO.listarTodos();
    }

    // Buscar alunos por nome
    public List<Aluno> buscarAlunosPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório para busca");
        }
        return alunoDAO.buscarPorNome(nome);
    }

    // Atualizar dados do aluno
    public void atualizarAluno(Aluno aluno) {
        if (aluno.getId() == null) {
            throw new IllegalArgumentException("ID do aluno não pode ser nulo");
        }

        Aluno alunoExistente = alunoDAO.buscarPorId(aluno.getId());
        if (alunoExistente == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }

        alunoDAO.atualizar(aluno);
    }

    // Trocar plano do aluno
    public void trocarPlano(Long alunoId, Long novoPlanoId) {
        Aluno aluno = alunoDAO.buscarPorId(alunoId);
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }

        Plano novoPlano = planoDAO.buscarPorId(novoPlanoId);
        if (novoPlano == null || !novoPlano.getAtivo()) {
            throw new IllegalArgumentException("Plano inválido ou inativo");
        }

        aluno.setPlano(novoPlano);
        alunoDAO.atualizar(aluno);
    }

    // Deletar aluno
    public void deletarAluno(Long id) {
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }

        alunoDAO.deletar(id);
    }

    // Listar alunos por plano
    public List<Aluno> listarAlunosPorPlano(Long planoId) {
        if (planoId == null || planoId <= 0) {
            throw new IllegalArgumentException("ID do plano inválido");
        }
        return alunoDAO.buscarPorPlano(planoId);
    }

    // Métodos auxiliares de validação
    private boolean validarCPF(String cpf) {
        // Validação simplificada - em produção usar validação completa
        if (cpf == null) return false;
        cpf = cpf.replaceAll("[^0-9]", "");
        return cpf.length() == 11;
    }

    private boolean validarEmail(String email) {
        if (email == null) return false;
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private boolean verificarIdadeMinima(Date dataNascimento, int idadeMinima) {
        if (dataNascimento == null) return false;

        Calendar hoje = Calendar.getInstance();
        Calendar nascimento = Calendar.getInstance();
        nascimento.setTime(dataNascimento);

        int idade = hoje.get(Calendar.YEAR) - nascimento.get(Calendar.YEAR);

        if (hoje.get(Calendar.DAY_OF_YEAR) < nascimento.get(Calendar.DAY_OF_YEAR)) {
            idade--;
        }

        return idade >= idadeMinima;
    }
}