public interface Validador {
    String getNome();
    long getTimeoutMs();
    void setProximo(Validador proximo);
    ResultadoValidacao validar(DocumentoNFe doc, GerenciadorValidacao ctx);
}
