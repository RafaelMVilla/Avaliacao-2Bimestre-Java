import java.util.HashMap;
import java.util.Map;

public class DocumentoNFe {
    private String id;
    private String xml;
    private boolean certificadoValido;
    private boolean regrasFiscaisOk;
    private boolean duplicadoNoBD;
    private boolean inseridoNoBD;
    private boolean sefazDisponivel;

    private final Map<String, Object> atributos = new HashMap<>();

    public DocumentoNFe(String id, String xml) {
        this.id = id;
        this.xml = xml;
    }

    public String getId() { return id; }
    public String getXml() { return xml; }

    public boolean isCertificadoValido() { return certificadoValido; }
    public void setCertificadoValido(boolean v) { certificadoValido = v; }

    public boolean isRegrasFiscaisOk() { return regrasFiscaisOk; }
    public void setRegrasFiscaisOk(boolean v) { regrasFiscaisOk = v; }

    public boolean isDuplicadoNoBD() { return duplicadoNoBD; }
    public void setDuplicadoNoBD(boolean v) { duplicadoNoBD = v; }

    public boolean isInseridoNoBD() { return inseridoNoBD; }
    public void setInseridoNoBD(boolean v) { inseridoNoBD = v; }

    public boolean isSefazDisponivel() { return sefazDisponivel; }
    public void setSefazDisponivel(boolean v) { sefazDisponivel = v; }

    public Map<String, Object> getAtributos() { return atributos; }
}
