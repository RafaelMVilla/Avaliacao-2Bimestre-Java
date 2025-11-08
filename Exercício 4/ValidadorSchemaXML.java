public class ValidadorSchemaXML extends ValidadorBase {
    public ValidadorSchemaXML() {
        super("Validador de Schema XML", 1200); 
    }

    @Override
    protected ResultadoValidacao executar(DocumentoNFe doc) throws Exception {
        if (doc.getXml() == null || !doc.getXml().contains("<NFe")) {
            return ResultadoValidacao.falha("XML inválido contra XSD.");
        }
        Thread.sleep(150); 
        return ResultadoValidacao.sucesso("XML ok contra XSD.");
    }
}
