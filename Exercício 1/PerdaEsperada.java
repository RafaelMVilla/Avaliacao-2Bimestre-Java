import java.text.NumberFormat;
import java.util.Locale;

public class PerdaEsperada implements AlgoritmoRisco {

    @Override
    public String getNome() {
        return "Perda Esperada (ES)";
    }

    @Override
    public String calcular(ContextoRisco ctx) {
        double z = aproximarZ(ctx.getNivelConfianca());
        double dias = ctx.getHorizonteDias() <= 0 ? 1 : ctx.getHorizonteDias();
        double t = Math.sqrt(dias / 252.0);
        double var = ctx.getValorCarteira() * ctx.getVolatilidade() * z * t;
        double es = var * 1.10;

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return "Resultado (ES): " + nf.format(es) + " (aprox. 10% acima do VaR).";
    }

    private double aproximarZ(double cl) {
        if (cl <= 0.90) return 1.28;
        if (cl >= 0.99) return 2.33;
        double x = (cl - 0.95) / (0.99 - 0.95);
        return 1.65 + x * (2.33 - 1.65);
    }
}
