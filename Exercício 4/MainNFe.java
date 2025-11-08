import java.util.Scanner;

//Utilizei o padrão Chain of Responsibility foi utilizado para organizar os validadores em uma cadeia flexível, permitindo que cada um execute sua responsabilidade de forma independente e condicional. Isso facilita a inclusão ou remoção de etapas (OCP), evita código monolítico, habilita rollback e o uso do circuit breaker, mantendo o sistema aderente ao SOLID, especialmente SRP e DIP.

public class MainNFe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        DocumentoNFe doc = new DocumentoNFe("NF123", "<NFe>...</NFe>");
        doc.setCertificadoValido(true);
        doc.setRegrasFiscaisOk(true);
        doc.setDuplicadoNoBD(false);
        doc.setSefazDisponivel(true);


        Validador v1 = new ValidadorSchemaXML();
        Validador v2 = new ValidadorCertificadoDigital();
        Validador v3 = new ValidadorRegrasFiscais();
        Validador v4 = new ValidadorBancoDados();
        Validador v5 = new ValidadorServicoSEFAZ();
        v1.setProximo(v2); v2.setProximo(v3); v3.setProximo(v4); v4.setProximo(v5);

        GerenciadorValidacao ctx = new GerenciadorValidacao();

        while (true) {
            System.out.println("\n=== Validação NF-e (Chain of Responsibility) ===");
            System.out.println("Documento: " + doc.getId());
            System.out.println("Certificado válido: " + doc.isCertificadoValido());
            System.out.println("Regras fiscais ok: " + doc.isRegrasFiscaisOk());
            System.out.println("Duplicado no BD: " + doc.isDuplicadoNoBD());
            System.out.println("SEFAZ disponível: " + doc.isSefazDisponivel());
            System.out.println("Inserido no BD (após validar): " + doc.isInseridoNoBD());
            System.out.println("\nMenu:");
            System.out.println("1) Rodar cadeia de validação");
            System.out.println("2) Alternar certificado válido");
            System.out.println("3) Alternar regras fiscais ok");
            System.out.println("4) Alternar duplicidade no BD");
            System.out.println("5) Alternar disponibilidade SEFAZ");
            System.out.println("6) Sair");
            System.out.print("Opção: ");
            String op = sc.nextLine().trim();

            if ("6".equals(op)) break;

            switch (op) {
                case "1": {
                    ctx.setDocumentoAtual(doc);
                    ResultadoValidacao res = v1.validar(doc, ctx);
                    System.out.println("Status: " + res.getStatus());
                    System.out.println("Mensagem: " + res.getMensagem());
                    break;
                }
                case "2": doc.setCertificadoValido(!doc.isCertificadoValido()); break;
                case "3": doc.setRegrasFiscaisOk(!doc.isRegrasFiscaisOk()); break;
                case "4": doc.setDuplicadoNoBD(!doc.isDuplicadoNoBD()); break;
                case "5": doc.setSefazDisponivel(!doc.isSefazDisponivel()); break;
                default: System.out.println("Opção inválida."); 
            }
        }
        sc.close();
        System.out.println("Encerrado.");
    }
}
