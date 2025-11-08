public class ValidadorCertificadoDigital extends ValidadorBase {
    public ValidadorCertificadoDigital() {
        super("Validador de Certificado Digital", 1500);
    }

    @Override
    protected ResultadoValidacao executar(DocumentoNFe doc) throws Exception {
        Thread.sleep(200);
        if (!doc.isCertificadoValido()) {
            return ResultadoValidacao.falha("Certificado expirado/revogado.");
        }
        return ResultadoValidacao.sucesso("Certificado válido.");
    }
}
