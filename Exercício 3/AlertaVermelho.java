public class AlertaVermelho implements EstadoUsina {
    @Override public String nome() { return "ALERTA_VERMELHO"; }

    @Override
    public void avaliarTransicao(ControladorUsina ctl, ContextoSensores ctx) {
        if (!ctx.isResfriamentoOK()) {
            ctl.setEstado(new Emergencia());
            return;
        }
        if (ctx.getTemperaturaC() <= 400.0) {
            ctl.setEstado(new AlertaAmarelo());
        }
    }
}
