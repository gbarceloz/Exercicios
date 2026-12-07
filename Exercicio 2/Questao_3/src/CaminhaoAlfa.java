
import java.util.ArrayList;
import java.util.List;

public class CaminhaoAlfa extends Caminhao {

    private final int quantidade;
    private int pesoTotal = 0;

    private final List<Pluviometro> pluviometros = new ArrayList<>();

    public CaminhaoAlfa(int quantidade) {
        super(quantidade);
        this.quantidade = quantidade;
    }

    @Override
    public void inserePluviometro(Pluviometro pluviometro) {

        if (pluviometros.size() >= quantidade) {
            System.out.println("Quantidade máxima atingida.");
            return;
        }

        if (pesoTotal + pluviometro.getPeso() <= 5000) {

            pluviometros.add(pluviometro);

            pesoTotal += pluviometro.getPeso();

        } else {

            System.out.println("Limite de peso do Alfa ultrapassado.");
        }
    }

    @Override
    public List<Pluviometro> getPluviometros() {
        return List.copyOf(pluviometros);
    }

    @Override
    public String getTipo() {
        return "Alfa";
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
