package service;

import dao.PlanoDAO;
import model.Plano;
import java.util.List;

/**
 * Camada de Negócio - PlanoService
 * Contém as regras de negócio relacionadas aos Planos
 */
public class PlanoService {

    private PlanoDAO planoDAO;

    public PlanoService() {
        this.planoDAO = new PlanoDAO();
    }

    // Criar novo plano com validações
    public void criarPlano(Plano plano) {
        // Validações de negócio
        if (plano.getNome() == null || plano.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do plano é obrigatório");
        }

        if (plano.getValorMensal() == null || plano.getValorMensal() <= 0) {
            throw new IllegalArgumentException("Valor mensal deve ser maior que zero");
        }

        if (plano.getDuracaoMeses() == null || plano.getDuracaoMeses() <= 0) {
            throw new IllegalArgumentException("Duração deve ser maior que zero");
        }

        planoDAO.criar(plano);
    }

    // Buscar plano por ID
    public Plano buscarPlanoPorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return planoDAO.buscarPorId(id);
    }

    // Listar todos os planos
    public List<Plano> listarTodosPlanos() {
        return planoDAO.listarTodos();
    }

    // Listar apenas planos ativos
    public List<Plano> listarPlanosAtivos() {
        return planoDAO.buscarAtivos();
    }

    // Atualizar plano com validações
    public void atualizarPlano(Plano plano) {
        if (plano.getId() == null) {
            throw new IllegalArgumentException("ID do plano não pode ser nulo");
        }

        Plano planoExistente = planoDAO.buscarPorId(plano.getId());
        if (planoExistente == null) {
            throw new IllegalArgumentException("Plano não encontrado");
        }

        if (plano.getValorMensal() != null && plano.getValorMensal() <= 0) {
            throw new IllegalArgumentException("Valor mensal deve ser maior que zero");
        }

        planoDAO.atualizar(plano);
    }

    // Desativar plano (ao invés de deletar)
    public void desativarPlano(Long id) {
        Plano plano = planoDAO.buscarPorId(id);
        if (plano == null) {
            throw new IllegalArgumentException("Plano não encontrado");
        }

        plano.setAtivo(false);
        planoDAO.atualizar(plano);
    }

    // Deletar plano (usar com cuidado)
    public void deletarPlano(Long id) {
        Plano plano = planoDAO.buscarPorId(id);
        if (plano == null) {
            throw new IllegalArgumentException("Plano não encontrado");
        }

        // Verificar se há alunos vinculados
        if (plano.getAlunos() != null && !plano.getAlunos().isEmpty()) {
            throw new IllegalStateException("Não é possível deletar plano com alunos vinculados");
        }

        planoDAO.deletar(id);
    }

    // Buscar planos por faixa de preço
    public List<Plano> buscarPlanosPorPreco(Double valorMin, Double valorMax) {
        if (valorMin < 0 || valorMax < 0 || valorMin > valorMax) {
            throw new IllegalArgumentException("Faixa de preço inválida");
        }
        return planoDAO.buscarPorFaixaPreco(valorMin, valorMax);
    }

    // Calcular valor total do plano
    public Double calcularValorTotal(Long planoId) {
        Plano plano = planoDAO.buscarPorId(planoId);
        if (plano == null) {
            throw new IllegalArgumentException("Plano não encontrado");
        }
        return plano.getValorMensal() * plano.getDuracaoMeses();
    }
}