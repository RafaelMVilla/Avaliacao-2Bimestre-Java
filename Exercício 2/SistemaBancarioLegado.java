import java.util.HashMap;
import java.util.UUID;

public class SistemaBancarioLegado {

    public HashMap<String, Object> processarTransacao(HashMap<String, Object> p) {
        boolean aprovado = ((String)p.get("numeroCartao")).endsWith("5"); // Regra dummy
        String cod = aprovado ? UUID.randomUUID().toString().substring(0,8).toUpperCase() : null;

        HashMap<String, Object> resp = new HashMap<>();
        resp.put("status", aprovado ? 1 : 0);
        resp.put("codigoAutorizacao", cod);
        resp.put("mensagem", aprovado ? "Aprovado" : "Negado pelo emissor");
        return resp;
    }
}
