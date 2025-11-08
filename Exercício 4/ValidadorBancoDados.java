public class ValidadorBancoDados extends ValidadorBase implements Reversivel {
    public ValidadorBancoDados() {
        super("Validador de Banco de Dados", 1200);
    }

    @Override
    protected ResultadoValidacao executar(DocumentoNFe doc) throws Exception {
        Thread.sleep(150);
        if (doc.isDuplicadoNoBD()) {
            return ResultadoValidacao.falha("NF-e duplicada no banco.");
        }
        doc.setInseridoNoBD(true);
        doc.getAtributos().put("chaveInsercao", "INS-" + doc.getId());
        return ResultadoValidacao.sucesso("Registro inserido no banco (simulação).");
    }

    @Override
    public void rollback(DocumentoNFe doc) {
        doc.setInseridoNoBD(false);
        doc.getAtributos().remove("chaveInsercao");
        System.out.println("[ROLLBACK] Removido registro inserido no banco para NF " + doc.getId());
    }
}
