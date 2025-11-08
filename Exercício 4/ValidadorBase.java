public abstract class ValidadorBase implements Validador {
    private final String nome;
    private final long timeoutMs;
    private Validador proximo;

    protected ValidadorBase(String nome, long timeoutMs) {
        this.nome = nome;
        this.timeoutMs = timeoutMs;
    }

    public String getNome() { return nome; }
    public long getTimeoutMs() { return timeoutMs; }

    public void setProximo(Validador proximo) { this.proximo = proximo; }

    protected abstract ResultadoValidacao executar(DocumentoNFe doc) throws Exception;

    @Override
    public ResultadoValidacao validar(DocumentoNFe doc, GerenciadorValidacao ctx) {
        if (ctx.circuitoAberto()) {
            return ResultadoValidacao.interrompido("Circuit breaker acionado (falhas consecutivas >= 3).");
        }
        long inicio = System.currentTimeMillis();
        try {
            ResultadoValidacao r = executar(doc);

            long duracao = System.currentTimeMillis() - inicio;
            if (duracao > getTimeoutMs()) {
                ctx.registrarFalha();
                ctx.executarRollback();
                return ResultadoValidacao.falha("Timeout em " + getNome() + " (" + duracao + "ms > " + getTimeoutMs() + "ms).");
            }

            if (r.getStatus() == ResultadoValidacao.Status.SUCESSO) {
                ctx.zerarFalhas();
                if (this instanceof Reversivel) {
                    ctx.empilharReversivel((Reversivel)this);
                }
                if (proximo != null) {
                    return proximo.validar(doc, ctx);
                }
                return r; 
            } else {
                ctx.registrarFalha();
                ctx.executarRollback();
                return r;
            }

        } catch (Exception ex) {
            ctx.registrarFalha();
            ctx.executarRollback();
            return ResultadoValidacao.falha(getNome() + " lançou exceção: " + ex.getMessage());
        }
    }
}
