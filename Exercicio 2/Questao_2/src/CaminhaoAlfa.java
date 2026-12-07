
import java.util.ArrayList;
import java.util.List;

public class CaminhaoAlfa extends Caminhao {

    private int pesoTotal = 0;

    private final int LIMITE = 5000;

    private List<Pluviometro> pluviometros = new ArrayList<>();

    public CaminhaoAlfa(int quantidade) {
        super(quantidade);
    }

    @Override
    public void inserePluviometro(Pluviometro pluviometro) {

        if (pesoTotal + pluviometro.getPeso() <= LIMITE) {

            pluviometros.add(pluviometro);

            pesoTotal += pluviometro.getPeso();

        } else {

            System.out.println("Caminhão cheio!");

        }
    }
}
