import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorValidacao {
    private int falhasConsecutivas = 0;
    private final int limiteFalhas = 3; 
    private final Deque<Reversivel> pilhaRollback = new ArrayDeque<>();

    public boolean circuitoAberto() {
        return falhasConsecutivas >= limiteFalhas;
    }

    public void registrarFalha() {
        falhasConsecutivas++;
    }

    public void zerarFalhas() {
        falhasConsecutivas = 0;
    }

    public void empilharReversivel(Reversivel r) {
        pilhaRollback.push(r);
    }

    public void executarRollback() {
        while (!pilhaRollback.isEmpty()) {
            try {
                pilhaRollback.pop().rollback(nullSafeDoc);
            } catch (Exception ignored) {}
        }
    }

    private DocumentoNFe nullSafeDoc;
    public void setDocumentoAtual(DocumentoNFe d) { this.nullSafeDoc = d; }
}
