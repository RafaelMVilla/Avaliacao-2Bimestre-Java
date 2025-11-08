public class ValidadorServicoSEFAZ extends ValidadorBase {
    public ValidadorServicoSEFAZ() {
        super("Validador de Serviço SEFAZ", 2500);
    }

    @Override
    protected ResultadoValidacao executar(DocumentoNFe doc) throws Exception {
        Thread.sleep(300);
        if (!doc.isSefazDisponivel()) {
            return ResultadoValidacao.falha("SEFAZ indisponível no momento.");
        }
        return ResultadoValidacao.sucesso("SEFAZ consultada com sucesso.");
    }
}
