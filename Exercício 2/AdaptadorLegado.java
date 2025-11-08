import java.util.HashMap;

public class AdaptadorLegado implements ProcessadorTransacoes {

    private final SistemaBancarioLegado legado;

    public AdaptadorLegado(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public RespostaAutorizacao autorizar(String cartao, double valor, String moeda) {
        int codigoMoeda;
        switch (moeda.toUpperCase()) {
            case "USD": codigoMoeda = 1; break;
            case "EUR": codigoMoeda = 2; break;
            default: codigoMoeda = 3;
        }

        HashMap<String, Object> req = new HashMap<>();
        req.put("numeroCartao", cartao);
        req.put("valor", valor);
        req.put("codigoMoeda", codigoMoeda);
        req.put("canal", "ECOM");

        HashMap<String, Object> resp = legado.processarTransacao(req);

        boolean aprovado = ((int) resp.get("status")) == 1;
        String codigo = (String) resp.get("codigoAutorizacao");
        String mensagem = (String) resp.get("mensagem");

        return new RespostaAutorizacao(aprovado, codigo, mensagem);
    }
}
