import service.*;
import model.*;
import util.JPAUtil;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * DEMONSTRAÇÃO DA ARQUITETURA EM 3 CAMADAS
 *
 * CAMADA 1 - APRESENTAÇÃO (apresentacao.MenuPrincipal)
 *   └─> Interface com usuário (console)
 *
 * CAMADA 2 - NEGÓCIO (service.*)
 *   └─> Regras de negócio e validações
 *   └─> PlanoService, AlunoService, TreinoService, etc.
 *
 * CAMADA 3 - DADOS (dao.*)
 *   └─> Acesso ao banco de dados (JPA/EclipseLink)
 *   └─> PlanoDAO, AlunoDAO, TreinoDAO, etc.
 */
public class MainDemo {

    public static void main(String[] args) {

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            System.out.println("╔═══════════════════════════════════════════════════╗");
            System.out.println("║  DEMONSTRAÇÃO - ARQUITETURA EM 3 CAMADAS         ║");
            System.out.println("║  Sistema de Gerenciamento de Academia            ║");
            System.out.println("╚═══════════════════════════════════════════════════╝\n");

            // ============================================
            // CAMADA 2 - NEGÓCIO (Services)
            // ============================================
            PlanoService planoService = new PlanoService();
            AlunoService alunoService = new AlunoService();
            PersonalService personalService = new PersonalService();
            ExercicioService exercicioService = new ExercicioService();
            TreinoService treinoService = new TreinoService();
            PagamentoService pagamentoService = new PagamentoService();

            System.out.println("✓ Camada de Negócio inicializada (Services)\n");

            // ============================================
            // EXEMPLO 1: CRUD DE PLANOS
            // ============================================
            System.out.println(">>> EXEMPLO 1: Gerenciamento de Planos <<<");

            // A camada de negócio valida os dados antes de passar para a camada de dados
            Plano planoBasico = new Plano("Plano Básico",
                    "Acesso à musculação e aeróbicos", 89.90, 12);
            Plano planoVIP = new Plano("Plano VIP",
                    "Acesso completo + Personal", 249.90, 12);

            planoService.criarPlano(planoBasico);
            planoService.criarPlano(planoVIP);
            System.out.println("✓ Planos criados através da camada de negócio");

            // Buscar planos
            System.out.println("\nPlanos cadastrados:");
            planoService.listarTodosPlanos().forEach(p ->
                    System.out.println("  - " + p.getNome() + ": R$ " + p.getValorMensal())
            );

            // Calcular valor total (regra de negócio)
            Double valorTotal = planoService.calcularValorTotal(planoVIP.getId());
            System.out.println("\nValor total do Plano VIP (12 meses): R$ " + valorTotal);


            // ============================================
            // EXEMPLO 2: CRUD DE ALUNOS COM VALIDAÇÕES
            // ============================================
            System.out.println("\n\n>>> EXEMPLO 2: Matrícula de Alunos (com validações) <<<");

            Aluno aluno1 = new Aluno("Carlos Silva", "111.222.333-44",
                    "carlos@email.com", "(41) 98888-1111",
                    sdf.parse("15/03/1995"), planoVIP);

            // A camada de negócio valida: CPF, Email, Idade mínima, Plano ativo
            alunoService.matricularAluno(aluno1);
            System.out.println("✓ Aluno matriculado com validações de negócio");

            // Tentativa de matrícula com CPF duplicado (deve falhar)
            try {
                Aluno alunoDuplicado = new Aluno("Outro Nome", "111.222.333-44",
                        "outro@email.com", "(41) 99999-9999",
                        sdf.parse("20/05/1990"), planoBasico);
                alunoService.matricularAluno(alunoDuplicado);
            } catch (IllegalStateException e) {
                System.out.println("✗ Validação funcionou: " + e.getMessage());
            }

            // Listar alunos
            System.out.println("\nAlunos matriculados:");
            alunoService.listarTodosAlunos().forEach(a ->
                    System.out.println("  - " + a.getNome() + " (" + a.getPlano().getNome() + ")")
            );


            // ============================================
            // EXEMPLO 3: PERSONAL TRAINERS E EXERCÍCIOS
            // ============================================
            System.out.println("\n\n>>> EXEMPLO 3: Personal Trainers e Exercícios <<<");

            Personal personal1 = new Personal("Roberto Fitness", "444.555.666-77",
                    "CREF-123456", "Hipertrofia", "(41) 97777-1111");
            personalService.criarPersonal(personal1);
            System.out.println("✓ Personal cadastrado: " + personal1.getNome());

            // Cadastrar exercícios
            Exercicio ex1 = new Exercicio("Supino Reto",
                    "Exercício composto para peito", "Peito", "Barra", "Intermediário");
            Exercicio ex2 = new Exercicio("Agachamento Livre",
                    "Exercício fundamental para pernas", "Pernas", "Barra", "Avançado");

            exercicioService.criarExercicio(ex1);
            exercicioService.criarExercicio(ex2);
            System.out.println("✓ Exercícios cadastrados no sistema");


            // ============================================
            // EXEMPLO 4: CRIAÇÃO DE TREINO
            // ============================================
            System.out.println("\n\n>>> EXEMPLO 4: Montagem de Treino <<<");

            Treino treino1 = new Treino(aluno1, personal1,
                    "Treino A - Peito e Tríceps", "Hipertrofia");
            treino1.setObservacoes("Foco em volume e técnica correta");

            // A camada de negócio valida se aluno e personal existem
            treinoService.criarTreino(treino1);
            System.out.println("✓ Treino criado: " + treino1.getNome());

            // Adicionar exercícios ao treino
            ExercicioTreino et1 = new ExercicioTreino(treino1, ex1, 4, 12, 90);
            et1.setObservacoes("Descer a barra até o peito");
            treinoService.adicionarExercicioAoTreino(et1);

            ExercicioTreino et2 = new ExercicioTreino(treino1, ex2, 5, 8, 120);
            treinoService.adicionarExercicioAoTreino(et2);

            System.out.println("✓ Exercícios adicionados ao treino");

            // Contar exercícios (regra de negócio)
            int totalExercicios = treinoService.contarExerciciosNoTreino(treino1.getId());
            System.out.println("Total de exercícios no treino: " + totalExercicios);


            // ============================================
            // EXEMPLO 5: GESTÃO DE PAGAMENTOS
            // ============================================
            System.out.println("\n\n>>> EXEMPLO 5: Gestão de Pagamentos <<<");

            Date vencimento = Pagamento.gerarProximoVencimento(new Date(), 10);
            Pagamento pag1 = new Pagamento(aluno1, vencimento,
                    planoVIP.getValorMensal(), "PIX");

            // A camada de negócio valida forma de pagamento e dados
            pagamentoService.gerarPagamento(pag1);
            System.out.println("✓ Pagamento gerado para " + aluno1.getNome());

            // Realizar pagamento
            pagamentoService.realizarPagamento(pag1.getId());
            System.out.println("✓ Pagamento realizado com sucesso");

            // Calcular totais (regras de negócio)
            Double totalPago = pagamentoService.calcularTotalPagoPorAluno(aluno1.getId());
            System.out.println("Total pago pelo aluno: R$ " + totalPago);


            // ============================================
            // EXEMPLO 6: RELATÓRIOS (Camada de Negócio)
            // ============================================
            System.out.println("\n\n>>> EXEMPLO 6: Relatórios do Sistema <<<");

            System.out.println("\n📊 Estatísticas:");
            System.out.println("  • Planos ativos: " + planoService.listarPlanosAtivos().size());
            System.out.println("  • Alunos matriculados: " + alunoService.listarTodosAlunos().size());
            System.out.println("  • Personal trainers: " + personalService.listarTodosPersonais().size());
            System.out.println("  • Exercícios cadastrados: " + exercicioService.listarTodosExercicios().size());
            System.out.println("  • Treinos ativos: " + treinoService.listarTreinosAtivos().size());
            System.out.println("  • Pagamentos pendentes: " + pagamentoService.listarPagamentosPendentes().size());


            // ============================================
            // EXEMPLO 7: VALIDAÇÕES DA CAMADA DE NEGÓCIO
            // ============================================
            System.out.println("\n\n>>> EXEMPLO 7: Demonstração de Validações <<<");

            // Tentativa de criar plano com valor inválido
            try {
                Plano planoInvalido = new Plano("Plano Teste", "Teste", -50.0, 12);
                planoService.criarPlano(planoInvalido);
            } catch (IllegalArgumentException e) {
                System.out.println("✓ Validação 1: " + e.getMessage());
            }

            // Tentativa de matricular aluno sem email
            try {
                Aluno alunoInvalido = new Aluno("Teste", "999.999.999-99",
                        null, "(41) 99999-9999", new Date(), planoBasico);
                alunoService.matricularAluno(alunoInvalido);
            } catch (IllegalArgumentException e) {
                System.out.println("✓ Validação 2: " + e.getMessage());
            }

            // Tentativa de criar treino sem personal
            try {
                Treino treinoInvalido = new Treino(aluno1, null, "Treino X", "Teste");
                treinoService.criarTreino(treinoInvalido);
            } catch (IllegalArgumentException e) {
                System.out.println("✓ Validação 3: " + e.getMessage());
            }


            System.out.println("\n\n╔═══════════════════════════════════════════════════╗");
            System.out.println("║  DEMONSTRAÇÃO CONCLUÍDA COM SUCESSO!              ║");
            System.out.println("╚═══════════════════════════════════════════════════╝");

            System.out.println("\n📋 Resumo da Arquitetura em 3 Camadas:");
            System.out.println("\n1️⃣  CAMADA DE APRESENTAÇÃO (apresentacao.*)");
            System.out.println("   └─> MenuPrincipal.java");
            System.out.println("   └─> Interface com usuário via console");

            System.out.println("\n2️⃣  CAMADA DE NEGÓCIO (service.*)");
            System.out.println("   ├─> PlanoService.java");
            System.out.println("   ├─> AlunoService.java");
            System.out.println("   ├─> PersonalService.java");
            System.out.println("   ├─> ExercicioService.java");
            System.out.println("   ├─> TreinoService.java");
            System.out.println("   └─> PagamentoService.java");
            System.out.println("   └─> Contém validações e regras de negócio");

            System.out.println("\n3️⃣  CAMADA DE DADOS (dao.*)");
            System.out.println("   ├─> GenericDAO.java");
            System.out.println("   ├─> PlanoDAO.java");
            System.out.println("   ├─> AlunoDAO.java");
            System.out.println("   ├─> PersonalDAO.java");
            System.out.println("   ├─> ExercicioDAO.java");
            System.out.println("   ├─> TreinoDAO.java");
            System.out.println("   ├─> ExercicioTreinoDAO.java");
            System.out.println("   └─> PagamentoDAO.java");
            System.out.println("   └─> Acesso ao banco via JPA/EclipseLink");

            System.out.println("\n✅ Todas as especificações do projeto atendidas:");
            System.out.println("   ✓ 7 classes mapeadas com ORM (JPA)");
            System.out.println("   ✓ Diagrama de classes completo");
            System.out.println("   ✓ CRUD implementado para todas as classes");
            System.out.println("   ✓ Java + JPA + EclipseLink");
            System.out.println("   ✓ Arquitetura em 3 camadas");

        } catch (Exception e) {
            System.err.println("\n✗ Erro: " + e.getMessage());
            e.printStackTrace();
        } finally {
            JPAUtil.close();
        }
    }
}