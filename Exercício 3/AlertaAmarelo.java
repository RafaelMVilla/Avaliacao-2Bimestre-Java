public class AlertaAmarelo implements EstadoUsina {
    @Override public String nome() { return "ALERTA_AMARELO"; }

    @Override
    public void avaliarTransicao(ControladorUsina ctl, ContextoSensores ctx) {
        if (ctx.getTemperaturaC() <= 300.0) {
            ctl.setEstado(new OperacaoNormal());
            return;
        }
        if (ctx.getTemperaturaC() > 400.0 && ctl.getTempoAcima400s() >= 30) {
            ctl.setEstado(new AlertaVermelho());
        }
    }
}
