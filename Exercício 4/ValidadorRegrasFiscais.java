public class ValidadorRegrasFiscais extends ValidadorBase {
    public ValidadorRegrasFiscais() {
        super("Validador de Regras Fiscais", 2000);
    }

    @Override
    protected ResultadoValidacao executar(DocumentoNFe doc) throws Exception {
        Thread.sleep(250);
        if (!doc.isRegrasFiscaisOk()) {
            return ResultadoValidacao.falha("Cálculo de impostos inconsistente.");
        }
        return ResultadoValidacao.sucesso("Regras fiscais ok.");
    }
}
