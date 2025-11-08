import java.text.NumberFormat;
import java.util.Locale;

public class TesteEstresse implements AlgoritmoRisco {

    @Override
    public String getNome() {
        return "Teste de Estresse";
    }

    @Override
    public String calcular(ContextoRisco ctx) {
        double volChoque = ctx.getVolatilidade() * 1.5;
        double perda = ctx.getValorCarteira() * 0.05 * (1 + volChoque);

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return "Resultado (Stress): Perda simulada de " + nf.format(perda);
    }
}
