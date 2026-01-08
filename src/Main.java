import model.*;
import Repository.*;
import Service.*;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Repositories
        UsuarioRepository usuarioRepo = new UsuarioRepository();
        LancamentoRepository lancamentoRepo = new LancamentoRepository();

        // Services
        UsuarioService usuarioService = new UsuarioService(usuarioRepo);
        FinanceiroService financeiroService = new FinanceiroService(lancamentoRepo);

        Usuario usuarioLogado = null;
        int opcao;

        // MENU LOGIN
        while (usuarioLogado == null) {
            System.out.println("\n=== LOGIN ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Entrar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Senha: ");
                String senha = sc.nextLine();

                if (usuarioService.cadastrar(nome, email, senha)) {
                    System.out.println("Usuário cadastrado!");
                } else {
                    System.out.println("Erro no cadastro.");
                }
            }

            if (opcao == 2) {
                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Senha: ");
                String senha = sc.nextLine();

                usuarioLogado = usuarioService.login(email, senha);

                if (usuarioLogado == null) {
                    System.out.println("Login inválido.");
                }
            }
        }

        // MENU FINANCEIRO (SÓ APÓS LOGIN)
        do {
            System.out.println("\n=== CONTROLE FINANCEIRO ===");
            System.out.println("Usuário: " + usuarioLogado.getNome());
            System.out.println("1 - Adicionar Receita");
            System.out.println("2 - Adicionar Despesa");
            System.out.println("3 - Listar Lançamentos");
            System.out.println("4 - Ver Saldo");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Descrição: ");
                    String descR = sc.nextLine();

                    System.out.print("Valor: ");
                    double valR = sc.nextDouble();
                    sc.nextLine();

                    financeiroService.adicionarLancamento(
                            new Receitas(descR, valR, LocalDate.now(), Categoria.OUTROS)
                    );
                    break;

                case 2:
                    System.out.print("Descrição: ");
                    String descD = sc.nextLine();

                    System.out.print("Valor: ");
                    double valD = sc.nextDouble();
                    sc.nextLine();

                    financeiroService.adicionarLancamento(
                            new Despesas(descD, valD, LocalDate.now(), Categoria.OUTROS)
                    );
                    break;

                case 3:
                    for (Lancamento l : financeiroService.listar()) {
                        System.out.println(
                                l.getId() + " | " +
                                        l.getDescricao() + " | " +
                                        l.getCategoria() + " | " +
                                        l.getValor()
                        );
                    }
                    break;

                case 4:
                    System.out.println("Saldo: " + financeiroService.calcularSaldo());
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}
