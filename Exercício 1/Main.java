import java.util.Locale;
import java.util.Scanner;

// O padrão Strategy foi escolhido para permitir trocar os algoritmos de cálculo de risco em tempo de execução sem alterar o código do cliente. A classe de contexto centraliza os parâmetros financeiros, evitando repetição e facilitando o reuso. Assim, o sistema mantém baixo acoplamento e fica aberto para novas estratégias sem modificações na estrutura existente.
public class Main {

    private static void exibirTabela(CalculadoraRisco calc, ContextoRisco ctx, String ultimo) {
        String alg = (calc.getEstrategia() == null) ? "Nenhum" : calc.getEstrategia().getNome();

        String[][] dados = {
            {"Algoritmo Selecionado", alg},
            {"Valor da Carteira", String.format(new Locale("pt","BR"), "R$ %,.2f", ctx.getValorCarteira())},
            {"Volatilidade (%)", String.format(Locale.US, "%.2f", ctx.getVolatilidade()*100)},
            {"Nível de Confiança (%)", String.format(Locale.US, "%.2f", ctx.getNivelConfianca()*100)},
            {"Horizonte (dias)", String.format(Locale.US, "%.0f", ctx.getHorizonteDias())},
            {"Último Resultado", (ultimo == null ? "-" : ultimo)}
        };

        for (String[] d : dados) {
            System.out.printf("%-25s : %-15s\n", d[0], d[1]);
        }
    }

    private static double lerDouble(Scanner sc, String msg, double atual) {
        System.out.print(msg + " (atual " + atual + "): ");
        String line = sc.nextLine().trim();
        if (line.isEmpty()) return atual;
        try {
            return Double.parseDouble(line.replace(",", "."));
        } catch (Exception e) {
            System.out.println("Valor inválido. Mantendo o atual.");
            return atual;
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt","BR"));
        Scanner sc = new Scanner(System.in);

        ContextoRisco ctx = new ContextoRisco(1_000_000, 0.20, 0.95, 10);
        CalculadoraRisco calc = new CalculadoraRisco(new ValorEmRisco());
        String ultimo = null;

        while (true) {
            exibirTabela(calc, ctx, ultimo);

            System.out.println("\nMenu:");
            System.out.println("1) Trocar algoritmo");
            System.out.println("2) Alterar parâmetros");
            System.out.println("3) Calcular");
            System.out.println("4) Sair");
            System.out.print("Opção: ");
            String op = sc.nextLine();

            switch (op) {
                case "1":
                    System.out.println("1) Valor em Risco (VaR)");
                    System.out.println("2) Perda Esperada (ES)");
                    System.out.println("3) Teste de Estresse");
                    System.out.print("Escolha: ");
                    String es = sc.nextLine();
                    if (es.equals("1")) calc.setEstrategia(new ValorEmRisco());
                    else if (es.equals("2")) calc.setEstrategia(new PerdaEsperada());
                    else if (es.equals("3")) calc.setEstrategia(new TesteEstresse());
                    else System.out.println("Opção inválida.");
                    break;

                case "2":
                    ctx.setValorCarteira(lerDouble(sc, "Valor da carteira (R$)", ctx.getValorCarteira()));
                    ctx.setVolatilidade(lerDouble(sc, "Volatilidade (0.20 = 20%)", ctx.getVolatilidade()));
                    ctx.setNivelConfianca(lerDouble(sc, "Confiança (0.95 ou 0.99)", ctx.getNivelConfianca()));
                    ctx.setHorizonteDias(lerDouble(sc, "Horizonte em dias", ctx.getHorizonteDias()));
                    break;

                case "3":
                    ultimo = calc.calcular(ctx);
                    System.out.println("\n" + ultimo);
                    break;

                case "4":
                    System.out.println("Encerrando...");
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
