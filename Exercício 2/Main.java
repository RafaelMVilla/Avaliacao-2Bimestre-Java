import java.util.Locale;
import java.util.Scanner;

//O padrão Adapter foi utilizado para traduzir chamadas da interface moderna para o sistema legado e vice-versa, permitindo compatibilidade sem modificar nenhum dos dois sistemas. Dessa forma, garantimos baixo acoplamento e respeito aos princípios do SOLID, especialmente SRP e DIP.

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt","BR"));
        Scanner sc = new Scanner(System.in);

        ProcessadorTransacoes proc = new AdaptadorLegado(new SistemaBancarioLegado());

        while (true) {
            System.out.println("\n=== Autorização de Transação ===");

            System.out.print("Cartão: ");
            String cartao = sc.nextLine().trim();

            System.out.print("Valor: ");
            double valor = Double.parseDouble(sc.nextLine().trim().replace(",", "."));

            System.out.print("Moeda (USD/EUR/BRL): ");
            String moeda = sc.nextLine().trim().toUpperCase();

            RespostaAutorizacao r = proc.autorizar(cartao, valor, moeda);

            System.out.println("\n--- Resultado ---");
            System.out.println("Aprovado: " + (r.isAprovado() ? "SIM" : "NÃO"));
            System.out.println("Código Autorização: " + (r.getCodigoAutorizacao() == null ? "-" : r.getCodigoAutorizacao()));
            System.out.println("Mensagem: " + r.getMensagem());

            System.out.println("\nDeseja realizar outra operação?");
            System.out.println("1) Sim");
            System.out.println("2) Não (sair)");
            System.out.print("Escolha: ");

            String op = sc.nextLine().trim();
            if (op.equals("2")) {
                System.out.println("Encerrando...");
                break;
            }
        }
    }
}
