
import java.util.List;

public abstract class Caminhao {

    public Caminhao(int quantidade) {
    }

    public abstract void inserePluviometro(Pluviometro pluviometro);

    public abstract List<Pluviometro> getPluviometros();

    public abstract String getTipo();

    public abstract long getCapacidadeTotal();
}
