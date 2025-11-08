public class ResultadoValidacao {
    public enum Status { SUCESSO, FALHA, INTERROMPIDO }

    private final Status status;
    private final String mensagem;

    public ResultadoValidacao(Status status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
    }

    public Status getStatus() { return status; }
    public String getMensagem() { return mensagem; }

    public static ResultadoValidacao sucesso(String msg) {
        return new ResultadoValidacao(Status.SUCESSO, msg);
    }
    public static ResultadoValidacao falha(String msg) {
        return new ResultadoValidacao(Status.FALHA, msg);
    }
    public static ResultadoValidacao interrompido(String msg) {
        return new ResultadoValidacao(Status.INTERROMPIDO, msg);
    }
}
