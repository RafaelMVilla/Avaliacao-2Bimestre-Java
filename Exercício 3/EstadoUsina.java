public interface EstadoUsina {
    String nome();
    void avaliarTransicao(ControladorUsina ctl, ContextoSensores ctx);
}
