public class CalculadoraRisco {
    private AlgoritmoRisco estrategia;

    public CalculadoraRisco(AlgoritmoRisco inicial) {
        this.estrategia = inicial;
    }

    public void setEstrategia(AlgoritmoRisco estrategia) {
        this.estrategia = estrategia;
    }

    public AlgoritmoRisco getEstrategia() {
        return estrategia;
    }

    public String calcular(ContextoRisco ctx) {
        if (estrategia == null) return "Nenhum algoritmo selecionado.";
        return estrategia.calcular(ctx);
    }
}
