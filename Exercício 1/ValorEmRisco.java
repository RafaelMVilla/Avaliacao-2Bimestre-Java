import java.text.NumberFormat;
import java.util.Locale;

public class ValorEmRisco implements AlgoritmoRisco {

    @Override
    public String getNome() {
        return "Valor em Risco (VaR)";
    }

    @Override
    public String calcular(ContextoRisco ctx) {
        double z = aproximarZ(ctx.getNivelConfianca());
        double dias = ctx.getHorizonteDias() <= 0 ? 1 : ctx.getHorizonteDias();
        double t = Math.sqrt(dias / 252.0);
        double var = ctx.getValorCarteira() * ctx.getVolatilidade() * z * t;

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return "Resultado (VaR): " + nf.format(var) + " para " + (int)dias +
               " dias, confiança de " + (int)(ctx.getNivelConfianca()*100) + "%.";
    }

    private double aproximarZ(double cl) {
        if (cl <= 0.90) return 1.28;
        if (cl >= 0.99) return 2.33;
        double x = (cl - 0.95) / (0.99 - 0.95);
        return 1.65 + x * (2.33 - 1.65);
    }
}
