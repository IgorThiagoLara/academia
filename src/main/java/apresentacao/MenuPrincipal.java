package apresentacao;

import service.*;
import model.*;
import util.JPAUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * Camada de Apresentação - MenuPrincipal
 * Interface com o usuário (console)
 */
public class MenuPrincipal {

    private Scanner scanner;
    private SimpleDateFormat sdf;

    // Services (Camada de Negócio)
    private PlanoService planoService;
    private AlunoService alunoService;
    private PersonalService personalService;
    private ExercicioService exercicioService;
    private TreinoService treinoService;
    private PagamentoService pagamentoService;

    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);
        this.sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Inicializar services
        this.planoService = new PlanoService();
        this.alunoService = new AlunoService();
        this.personalService = new PersonalService();
        this.exercicioService = new ExercicioService();
        this.treinoService = new TreinoService();
        this.pagamentoService = new PagamentoService();
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║  SISTEMA DE GERENCIAMENTO ACADEMIA  ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.println("\n[1] Gerenciar Planos");
            System.out.println("[2] Gerenciar Alunos");
            System.out.println("[3] Gerenciar Personal Trainers");
            System.out.println("[4] Gerenciar Exercícios");
            System.out.println("[5] Gerenciar Treinos");
            System.out.println("[6] Gerenciar Pagamentos");
            System.out.println("[7] Relatórios");
            System.out.println("[0] Sair");
            System.out.print("\nEscolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        menuPlanos();
                        break;
                    case 2:
                        menuAlunos();
                        break;
                    case 3:
                        menuPersonais();
                        break;
                    case 4:
                        menuExercicios();
                        break;
                    case 5:
                        menuTreinos();
                        break;
                    case 6:
                        menuPagamentos();
                        break;
                    case 7:
                        menuRelatorios();
                        break;
                    case 0:
                        System.out.println("\n✓ Encerrando sistema...");
                        break;
                    default:
                        System.out.println("\n✗ Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("\n✗ Erro: " + e.getMessage());
            }
        }

        scanner.close();
        JPAUtil.close();
    }

    // ========== MENU PLANOS ==========
    private void menuPlanos() {
        System.out.println("\n--- GERENCIAR PLANOS ---");
        System.out.println("[1] Criar Plano");
        System.out.println("[2] Listar Planos");
        System.out.println("[3] Buscar Plano");
        System.out.println("[4] Atualizar Plano");
        System.out.println("[5] Desativar Plano");
        System.out.print("\nEscolha: ");

        int opcao = Integer.parseInt(scanner.nextLine());

        switch (opcao) {
            case 1:
                criarPlano();
                break;
            case 2:
                listarPlanos();
                break;
            case 3:
                buscarPlano();
                break;
            case 4:
                atualizarPlano();
                break;
            case 5:
                desativarPlano();
                break;
        }
    }

    private void criarPlano() {
        System.out.println("\n--- CRIAR NOVO PLANO ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Valor Mensal: R$ ");
        Double valor = Double.parseDouble(scanner.nextLine());

        System.out.print("Duração (meses): ");
        Integer duracao = Integer.parseInt(scanner.nextLine());

        Plano plano = new Plano(nome, descricao, valor, duracao);
        planoService.criarPlano(plano);

        System.out.println("\n✓ Plano criado com sucesso!");
    }

    private void listarPlanos() {
        System.out.println("\n--- LISTA DE PLANOS ---");
        List<Plano> planos = planoService.listarTodosPlanos();

        if (planos.isEmpty()) {
            System.out.println("Nenhum plano cadastrado.");
        } else {
            for (Plano p : planos) {
                System.out.println("\nID: " + p.getId());
                System.out.println("Nome: " + p.getNome());
                System.out.println("Valor: R$ " + p.getValorMensal());
                System.out.println("Duração: " + p.getDuracaoMeses() + " meses");
                System.out.println("Ativo: " + (p.getAtivo() ? "Sim" : "Não"));
                System.out.println("---");
            }
        }
    }

    private void buscarPlano() {
        System.out.print("\nID do Plano: ");
        Long id = Long.parseLong(scanner.nextLine());

        Plano plano = planoService.buscarPlanoPorId(id);
        if (plano != null) {
            System.out.println("\n" + plano);
        } else {
            System.out.println("\nPlano não encontrado.");
        }
    }

    private void atualizarPlano() {
        System.out.print("\nID do Plano: ");
        Long id = Long.parseLong(scanner.nextLine());

        Plano plano = planoService.buscarPlanoPorId(id);
        if (plano == null) {
            System.out.println("\nPlano não encontrado.");
            return;
        }

        System.out.print("Novo valor (atual: " + plano.getValorMensal() + "): R$ ");
        Double novoValor = Double.parseDouble(scanner.nextLine());

        plano.setValorMensal(novoValor);
        planoService.atualizarPlano(plano);

        System.out.println("\n✓ Plano atualizado com sucesso!");
    }

    private void desativarPlano() {
        System.out.print("\nID do Plano: ");
        Long id = Long.parseLong(scanner.nextLine());

        planoService.desativarPlano(id);
        System.out.println("\n✓ Plano desativado com sucesso!");
    }

    // ========== MENU ALUNOS ==========
    private void menuAlunos() {
        System.out.println("\n--- GERENCIAR ALUNOS ---");
        System.out.println("[1] Matricular Aluno");
        System.out.println("[2] Listar Alunos");
        System.out.println("[3] Buscar Aluno");
        System.out.println("[4] Atualizar Aluno");
        System.out.println("[5] Deletar Aluno");
        System.out.print("\nEscolha: ");

        int opcao = Integer.parseInt(scanner.nextLine());

        switch (opcao) {
            case 1:
                matricularAluno();
                break;
            case 2:
                listarAlunos();
                break;
            case 3:
                buscarAluno();
                break;
            case 4:
                atualizarAluno();
                break;
            case 5:
                deletarAluno();
                break;
        }
    }

    private void matricularAluno() {
        System.out.println("\n--- MATRICULAR ALUNO ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Data de Nascimento (dd/MM/yyyy): ");
        Date dataNasc = null;
        try {
            dataNasc = sdf.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Data inválida!");
            return;
        }

        // Listar planos disponíveis
        System.out.println("\nPlanos Disponíveis:");
        List<Plano> planos = planoService.listarPlanosAtivos();
        for (Plano p : planos) {
            System.out.println(p.getId() + " - " + p.getNome() + " (R$ " + p.getValorMensal() + ")");
        }

        System.out.print("\nID do Plano: ");
        Long planoId = Long.parseLong(scanner.nextLine());
        Plano plano = planoService.buscarPlanoPorId(planoId);

        Aluno aluno = new Aluno(nome, cpf, email, telefone, dataNasc, plano);
        alunoService.matricularAluno(aluno);

        System.out.println("\n✓ Aluno matriculado com sucesso!");
    }

    private void listarAlunos() {
        System.out.println("\n--- LISTA DE ALUNOS ---");
        List<Aluno> alunos = alunoService.listarTodosAlunos();

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            for (Aluno a : alunos) {
                System.out.println("\nID: " + a.getId());
                System.out.println("Nome: " + a.getNome());
                System.out.println("CPF: " + a.getCpf());
                System.out.println("Plano: " + a.getPlano().getNome());
                System.out.println("---");
            }
        }
    }

    private void buscarAluno() {
        System.out.print("\nID do Aluno: ");
        Long id = Long.parseLong(scanner.nextLine());

        Aluno aluno = alunoService.buscarAlunoPorId(id);
        if (aluno != null) {
            System.out.println("\n" + aluno);
        } else {
            System.out.println("\nAluno não encontrado.");
        }
    }

    private void atualizarAluno() {
        System.out.print("\nID do Aluno: ");
        Long id = Long.parseLong(scanner.nextLine());

        Aluno aluno = alunoService.buscarAlunoPorId(id);
        if (aluno == null) {
            System.out.println("\nAluno não encontrado.");
            return;
        }

        System.out.print("Novo telefone (atual: " + aluno.getTelefone() + "): ");
        String novoTelefone = scanner.nextLine();

        aluno.setTelefone(novoTelefone);
        alunoService.atualizarAluno(aluno);

        System.out.println("\n✓ Aluno atualizado com sucesso!");
    }

    private void deletarAluno() {
        System.out.print("\nID do Aluno: ");
        Long id = Long.parseLong(scanner.nextLine());

        alunoService.deletarAluno(id);
        System.out.println("\n✓ Aluno deletado com sucesso!");
    }

    // ========== MENUS SIMPLIFICADOS (outros módulos) ==========
    private void menuPersonais() {
        System.out.println("\n[Módulo de Personais - Implementar menus similares]");
    }

    private void menuExercicios() {
        System.out.println("\n[Módulo de Exercícios - Implementar menus similares]");
    }

    private void menuTreinos() {
        System.out.println("\n[Módulo de Treinos - Implementar menus similares]");
    }

    private void menuPagamentos() {
        System.out.println("\n[Módulo de Pagamentos - Implementar menus similares]");
    }

    private void menuRelatorios() {
        System.out.println("\n--- RELATÓRIOS ---");
        System.out.println("[1] Total de Alunos por Plano");
        System.out.println("[2] Pagamentos Atrasados");
        System.out.println("[3] Treinos Ativos");
        System.out.print("\nEscolha: ");

        int opcao = Integer.parseInt(scanner.nextLine());

        switch (opcao) {
            case 2:
                List<Pagamento> atrasados = pagamentoService.listarPagamentosAtrasados();
                System.out.println("\n--- PAGAMENTOS ATRASADOS ---");
                System.out.println("Total: " + atrasados.size());
                break;
            case 3:
                List<Treino> ativos = treinoService.listarTreinosAtivos();
                System.out.println("\n--- TREINOS ATIVOS ---");
                System.out.println("Total: " + ativos.size());
                break;
        }
    }

    // Método main
    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.exibirMenu();
    }
}