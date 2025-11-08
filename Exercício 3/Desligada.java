public class Desligada implements EstadoUsina {
    @Override public String nome() { return "DESLIGADA"; }

    @Override
    public void avaliarTransicao(ControladorUsina ctl, ContextoSensores ctx) {

    }
}
