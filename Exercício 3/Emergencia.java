public class Emergencia implements EstadoUsina {
    @Override public String nome() { return "EMERGENCIA"; }

    @Override
    public void avaliarTransicao(ControladorUsina ctl, ContextoSensores ctx) {
    }
}
