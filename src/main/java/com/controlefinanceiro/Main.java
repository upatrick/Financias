package com.controlefinanceiro;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final FinanceiroService service = new FinanceiroService();

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("       CONTROLE FINANCEIRO");
        System.out.println("================================");

        boolean executando = true;
        while (executando) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> cadastrarLancamento(Tipo.RECEITA);
                case "2" -> cadastrarLancamento(Tipo.DESPESA);
                case "3" -> listarLancamentos();
                case "4" -> mostrarResumo();
                case "5" -> excluirLancamento();
                case "0" -> {
                    executando = false;
                    System.out.println("Dados salvos. Até mais!");
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("1 - Cadastrar receita");
        System.out.println("2 - Cadastrar despesa");
        System.out.println("3 - Listar lançamentos");
        System.out.println("4 - Ver resumo financeiro");
        System.out.println("5 - Excluir lançamento");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarLancamento(Tipo tipo) {
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine().trim();

        if (descricao.isBlank()) {
            System.out.println("A descrição não pode ficar vazia.");
            return;
        }

        System.out.print("Valor (ex.: 125,50): R$ ");
        String valorTexto = scanner.nextLine().trim().replace(",", ".");

        try {
            BigDecimal valor = new BigDecimal(valorTexto);
            if (valor.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("O valor deve ser maior que zero.");
                return;
            }

            Lancamento lancamento = service.adicionar(descricao, valor, tipo);
            System.out.println("Lançamento cadastrado! ID: " + lancamento.getId());
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido. Exemplo correto: 125,50");
        } catch (RuntimeException e) {
            System.out.println("Não foi possível salvar: " + e.getMessage());
        }
    }

    private static void listarLancamentos() {
        List<Lancamento> lancamentos = service.listar();

        if (lancamentos.isEmpty()) {
            System.out.println("Nenhum lançamento cadastrado.");
            return;
        }

        System.out.println();
        System.out.println("ID | TIPO    | DESCRIÇÃO                 | VALOR");
        System.out.println("-------------------------------------------------------");
        for (Lancamento item : lancamentos) {
            System.out.printf("%-2d | %-7s | %-25s | R$ %s%n",
                    item.getId(),
                    item.getTipo(),
                    limitar(item.getDescricao(), 25),
                    item.getValor().toPlainString());
        }
    }

    private static void mostrarResumo() {
        System.out.println();
        System.out.println("--------- RESUMO FINANCEIRO ---------");
        System.out.println("Receitas: R$ " + service.totalPorTipo(Tipo.RECEITA));
        System.out.println("Despesas: R$ " + service.totalPorTipo(Tipo.DESPESA));
        System.out.println("Saldo:    R$ " + service.calcularSaldo());
        System.out.println("-------------------------------------");
    }

    private static void excluirLancamento() {
        listarLancamentos();
        if (service.listar().isEmpty()) return;

        System.out.print("Digite o ID que deseja excluir: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            if (service.excluir(id)) {
                System.out.println("Lançamento excluído.");
            } else {
                System.out.println("Não existe lançamento com esse ID.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    private static String limitar(String texto, int tamanho) {
        return texto.length() <= tamanho ? texto : texto.substring(0, tamanho - 3) + "...";
    }
}
