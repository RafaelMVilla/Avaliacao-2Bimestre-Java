public class ContextoSensores {
    private double temperaturaC;
    private double pressaoBar;
    private double radiacaoSievert;
    private boolean resfriamentoOK;
    private long deltaSegundos; 

    public ContextoSensores(double temperaturaC, double pressaoBar, double radiacaoSievert,
                            boolean resfriamentoOK, long deltaSegundos) {
        this.temperaturaC = temperaturaC;
        this.pressaoBar = pressaoBar;
        this.radiacaoSievert = radiacaoSievert;
        this.resfriamentoOK = resfriamentoOK;
        this.deltaSegundos = Math.max(0, deltaSegundos);
    }

    public double getTemperaturaC() { return temperaturaC; }
    public double getPressaoBar() { return pressaoBar; }
    public double getRadiacaoSievert() { return radiacaoSievert; }
    public boolean isResfriamentoOK() { return resfriamentoOK; }
    public long getDeltaSegundos() { return deltaSegundos; }
}
