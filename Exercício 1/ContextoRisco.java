public class ContextoRisco {
    private double valorCarteira;
    private double volatilidade;
    private double nivelConfianca;
    private double horizonteDias;

    public ContextoRisco(double valorCarteira, double volatilidade, double nivelConfianca, double horizonteDias) {
        this.valorCarteira = valorCarteira;
        this.volatilidade = volatilidade;
        this.nivelConfianca = nivelConfianca;
        this.horizonteDias = horizonteDias;
    }

    public double getValorCarteira() { return valorCarteira; }
    public double getVolatilidade() { return volatilidade; }
    public double getNivelConfianca() { return nivelConfianca; }
    public double getHorizonteDias() { return horizonteDias; }

    public void setValorCarteira(double v) { this.valorCarteira = v; }
    public void setVolatilidade(double v) { this.volatilidade = v; }
    public void setNivelConfianca(double v) { this.nivelConfianca = v; }
    public void setHorizonteDias(double v) { this.horizonteDias = v; }
}
