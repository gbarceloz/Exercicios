
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CaminhaoBeta extends Caminhao {

    private List<Pluviometro> pluviometros = new ArrayList<>();

    private Set<String> tipos = new HashSet<>();

    public CaminhaoBeta(int quantidade) {
        super(quantidade);
    }

    @Override
    public void inserePluviometro(Pluviometro pluviometro) {

        if (tipos.add(pluviometro.getTipo())) {

            pluviometros.add(pluviometro);

        } else {

            System.out.println("Este tipo já está no caminhão!");

        }
    }
}
