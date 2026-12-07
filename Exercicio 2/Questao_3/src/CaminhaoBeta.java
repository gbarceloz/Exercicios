
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class CaminhaoBeta extends Caminhao {

    private final int quantidade;

    private final List<Pluviometro> pluviometros = new ArrayList<>();

    private final Set<String> tipos = new HashSet<>();

    public CaminhaoBeta(int quantidade) {
        super(quantidade);
        this.quantidade = quantidade;
    }

    @Override
    public void inserePluviometro(Pluviometro pluviometro) {

        if (pluviometros.size() >= quantidade) {
            System.out.println("Quantidade máxima atingida.");
            return;
        }

        String tipo = pluviometro.getTipo()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (tipos.add(tipo)) {

            pluviometros.add(pluviometro);

        } else {

            System.out.println("Tipo de pluviômetro já existente no Beta.");
        }
    }

    @Override
    public List<Pluviometro> getPluviometros() {
        return List.copyOf(pluviometros);
    }

    @Override
    public String getTipo() {
        return "Beta";
    }

    @Override
    public long getCapacidadeTotal() {

        long total = 0;

        for (Pluviometro p : pluviometros) {
            total += p.getCapacidade();
        }

        return total;
    }
}
