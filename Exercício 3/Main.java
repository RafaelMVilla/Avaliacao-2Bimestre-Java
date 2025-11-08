import java.util.Scanner;

//O padrão State foi utilizado porque permite encapsular as regras e transições de cada estado da usina em classes separadas, evitando condicionais complexas e prevenindo transições inseguras. Assim, o sistema permanece flexível, seguro e aderente ao SOLID, principalmente aos princípios SRP e OCP.

public class Main {
    private static void mostrarStatus(ControladorUsina ctl, ContextoSensores ctx) {
        System.out.println("=== STATUS ATUAL ===");
        System.out.println("Estado: " + ctl.estadoAtualNome());
        System.out.println("Temperatura (°C): " + ctx.getTemperaturaC());
        System.out.println("Pressão (bar): " + ctx.getPressaoBar());
        System.out.println("Radiação (Sv): " + ctx.getRadiacaoSievert());
        System.out.println("Resfriamento OK: " + (ctx.isResfriamentoOK() ? "Sim" : "Não"));
        System.out.println("Acima de 400°C (s): " + ctl.getTempoAcima400s());
        System.out.println("====================");
    }

    private static double lerDouble(Scanner sc, String prompt, double atual) {
        System.out.print(prompt + " (atual " + atual + "): ");
        String s = sc.nextLine().trim().replace(",", ".");
        if (s.isEmpty()) return atual;
        try { return Double.parseDouble(s); } catch (Exception e) { return atual; }
    }

    private static long lerLong(Scanner sc, String prompt, long atual) {
        System.out.print(prompt + " (atual " + atual + "): ");
        String s = sc.nextLine().trim();
        if (s.isEmpty()) return atual;
        try { return Long.parseLong(s); } catch (Exception e) { return atual; }
    }

    private static boolean lerBool(Scanner sc, String prompt, boolean atual) {
        System.out.print(prompt + " (atual " + (atual ? "Sim" : "Não") + ") [s/n]: ");
        String s = sc.nextLine().trim().toLowerCase();
        if (s.isEmpty()) return atual;
        return s.startsWith("s");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ControladorUsina ctl = new ControladorUsina(new Desligada());
        ContextoSensores ctx = new ContextoSensores(25.0, 1.0, 0.0, true, 0);

        while (true) {
            mostrarStatus(ctl, ctx);
            System.out.println("Menu:");
            System.out.println("1) Atualizar sensores");
            System.out.println("2) Avaliar transições");
            System.out.println("3) Ligar (DESLIGADA -> OPERACAO_NORMAL)");
            System.out.println("4) Forçar DESLIGAR (qualquer -> DESLIGADA)");
            System.out.println("5) Alternar MANUTENÇÃO (liga/desliga)");
            System.out.println("6) Sair");
            System.out.print("Opção: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": {
                    double t = lerDouble(sc, "Temperatura °C", ctx.getTemperaturaC());
                    double p = lerDouble(sc, "Pressão bar", ctx.getPressaoBar());
                    double r = lerDouble(sc, "Radiação Sv", ctx.getRadiacaoSievert());
                    boolean cool = lerBool(sc, "Resfriamento OK?", ctx.isResfriamentoOK());
                    long dt = lerLong(sc, "Segundos desde a última leitura", 0);
                    ctx = new ContextoSensores(t, p, r, cool, dt);
                    break;
                }
                case "2": {
                    ctl.avaliar(ctx);
                    System.out.println("Transições avaliadas.");
                    break;
                }
                case "3": {
                    if (ctl.estadoAtualNome().startsWith("MANUTENÇÃO")) {
                        System.out.println("Em MANUTENÇÃO: ligue/desligue livremente. Colocando OPERACAO_NORMAL.");
                        ctl.setEstado(new OperacaoNormal());
                    } else if (ctl.estadoAtualNome().equals("DESLIGADA")) {
                        ctl.setEstado(new OperacaoNormal());
                        System.out.println("Usina LIGADA -> OPERACAO_NORMAL.");
                    } else {
                        System.out.println("Já não está DESLIGADA.");
                    }
                    break;
                }
                case "4": {
                    ctl.setEstado(new Desligada());
                    System.out.println("Forçado: estado DESLIGADA.");
                    break;
                }
                case "5": {
                    if (ctl.isManutencaoAtiva()) {
                        ctl.desativarManutencao();
                        System.out.println("Modo MANUTENÇÃO: DESATIVADO.");
                    } else {
                        ctl.ativarManutencao();
                        System.out.println("Modo MANUTENÇÃO: ATIVADO (transições automáticas suspensas).");
                    }
                    break;
                }
                case "6": {
                    System.out.println("Encerrando.");
                    sc.close();
                    return;
                }
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
