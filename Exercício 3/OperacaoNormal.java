public class OperacaoNormal implements EstadoUsina {
    @Override public String nome() { return "OPERACAO_NORMAL"; }

    @Override
    public void avaliarTransicao(ControladorUsina ctl, ContextoSensores ctx) {
        if (ctx.getTemperaturaC() > 300.0) {
            ctl.setEstado(new AlertaAmarelo());
        }
    }
}
