public class ControladorUsina {
    private EstadoUsina estado;
    private boolean manutencaoAtiva = false;

    private long tempoAcima400s = 0;

    public ControladorUsina(EstadoUsina estadoInicial) {
        this.estado = estadoInicial;
    }

    public String estadoAtualNome() {
        return manutencaoAtiva ? "MANUTENÇÃO (sobreposição)" : estado.nome();
    }

    public void setEstado(EstadoUsina novo) { this.estado = novo; }

    public void ativarManutencao() { manutencaoAtiva = true; }
    public void desativarManutencao() { manutencaoAtiva = false; }
    public boolean isManutencaoAtiva() { return manutencaoAtiva; }

    public void acumularTempoAcima400(ContextoSensores ctx) {
        if (ctx.getTemperaturaC() > 400.0) {
            tempoAcima400s += ctx.getDeltaSegundos();
        } else {
            tempoAcima400s = 0;
        }
    }

    public long getTempoAcima400s() { return tempoAcima400s; }

    public void avaliar(ContextoSensores ctx) {
        acumularTempoAcima400(ctx);
        if (!manutencaoAtiva) {
            estado.avaliarTransicao(this, ctx);
        }
    }
}
