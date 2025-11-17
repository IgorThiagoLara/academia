package service;

import dao.PagamentoDAO;
import dao.AlunoDAO;
import model.Pagamento;
import model.Aluno;
import java.util.Date;
import java.util.List;

/**
 * Camada de Negócio - PagamentoService
 * Contém as regras de negócio relacionadas aos Pagamentos
 */
public class PagamentoService {

    private PagamentoDAO pagamentoDAO;
    private AlunoDAO alunoDAO;

    public PagamentoService() {
        this.pagamentoDAO = new PagamentoDAO();
        this.alunoDAO = new AlunoDAO();
    }

    // Gerar novo pagamento
    public void gerarPagamento(Pagamento pagamento) {
        // Validações de negócio
        if (pagamento.getAluno() == null) {
            throw new IllegalArgumentException("Aluno é obrigatório");
        }

        Aluno aluno = alunoDAO.buscarPorId(pagamento.getAluno().getId());
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }

        if (pagamento.getValor() == null || pagamento.getValor() <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }

        if (pagamento.getDataVencimento() == null) {
            throw new IllegalArgumentException("Data de vencimento é obrigatória");
        }

        if (pagamento.getFormaPagamento() == null || pagamento.getFormaPagamento().trim().isEmpty()) {
            throw new IllegalArgumentException("Forma de pagamento é obrigatória");
        }

        // Validar forma de pagamento
        String[] formasValidas = {"Dinheiro", "Cartão de Crédito", "Cartão de Débito", "PIX", "Boleto"};
        boolean formaValida = false;
        for (String forma : formasValidas) {
            if (forma.equalsIgnoreCase(pagamento.getFormaPagamento())) {
                formaValida = true;
                break;
            }
        }

        if (!formaValida) {
            throw new IllegalArgumentException("Forma de pagamento inválida");
        }

        pagamentoDAO.criar(pagamento);
    }

    // Buscar pagamento por ID
    public Pagamento buscarPagamentoPorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return pagamentoDAO.buscarPorId(id);
    }

    // Listar todos os pagamentos
    public List<Pagamento> listarTodosPagamentos() {
        return pagamentoDAO.listarTodos();
    }

    // Listar pagamentos de um aluno
    public List<Pagamento> listarPagamentosDoAluno(Long alunoId) {
        if (alunoId == null || alunoId <= 0) {
            throw new IllegalArgumentException("ID do aluno inválido");
        }
        return pagamentoDAO.buscarPorAluno(alunoId);
    }

    // Listar pagamentos pendentes
    public List<Pagamento> listarPagamentosPendentes() {
        return pagamentoDAO.buscarPendentes();
    }

    // Listar pagamentos atrasados
    public List<Pagamento> listarPagamentosAtrasados() {
        return pagamentoDAO.buscarAtrasados();
    }

    // Realizar pagamento
    public void realizarPagamento(Long pagamentoId) {
        Pagamento pagamento = pagamentoDAO.buscarPorId(pagamentoId);
        if (pagamento == null) {
            throw new IllegalArgumentException("Pagamento não encontrado");
        }

        if ("PAGO".equals(pagamento.getStatus())) {
            throw new IllegalStateException("Pagamento já foi realizado");
        }

        pagamento.setDataPagamento(new Date());
        pagamento.setStatus("PAGO");

        pagamentoDAO.atualizar(pagamento);
    }

    // Atualizar status de pagamentos atrasados
    public void atualizarStatusAtrasados() {
        List<Pagamento> atrasados = pagamentoDAO.buscarAtrasados();

        for (Pagamento pagamento : atrasados) {
            if (!"ATRASADO".equals(pagamento.getStatus())) {
                pagamento.setStatus("ATRASADO");
                pagamentoDAO.atualizar(pagamento);
            }
        }
    }

    // Atualizar pagamento
    public void atualizarPagamento(Pagamento pagamento) {
        if (pagamento.getId() == null) {
            throw new IllegalArgumentException("ID do pagamento não pode ser nulo");
        }

        Pagamento pagamentoExistente = pagamentoDAO.buscarPorId(pagamento.getId());
        if (pagamentoExistente == null) {
            throw new IllegalArgumentException("Pagamento não encontrado");
        }

        pagamentoDAO.atualizar(pagamento);
    }

    // Deletar pagamento
    public void deletarPagamento(Long id) {
        Pagamento pagamento = pagamentoDAO.buscarPorId(id);
        if (pagamento == null) {
            throw new IllegalArgumentException("Pagamento não encontrado");
        }

        if ("PAGO".equals(pagamento.getStatus())) {
            throw new IllegalStateException("Não é possível deletar um pagamento já realizado");
        }

        pagamentoDAO.deletar(id);
    }

    // Calcular total de pagamentos de um aluno
    public Double calcularTotalPagoPorAluno(Long alunoId) {
        List<Pagamento> pagamentos = pagamentoDAO.buscarPorAluno(alunoId);

        double total = 0.0;
        for (Pagamento pagamento : pagamentos) {
            if ("PAGO".equals(pagamento.getStatus())) {
                total += pagamento.getValor();
            }
        }

        return total;
    }

    // Calcular total pendente de um aluno
    public Double calcularTotalPendentePorAluno(Long alunoId) {
        List<Pagamento> pagamentos = pagamentoDAO.buscarPorAluno(alunoId);

        double total = 0.0;
        for (Pagamento pagamento : pagamentos) {
            if ("PENDENTE".equals(pagamento.getStatus()) || "ATRASADO".equals(pagamento.getStatus())) {
                total += pagamento.getValor();
            }
        }

        return total;
    }
}