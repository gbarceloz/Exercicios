
public class Main {

    public static void main(String[] args) {

        CaminhaoAlfa alfa = new CaminhaoAlfa(10);

        CaminhaoBeta beta = new CaminhaoBeta(10);

        Pluviometro p1 = new Pluviometro("A");
        Pluviometro p2 = new Pluviometro("B");
        Pluviometro p3 = new Pluviometro("A");

        alfa.inserePluviometro(p1);
        alfa.inserePluviometro(p2);
        alfa.inserePluviometro(p3);

        beta.inserePluviometro(p1);
        beta.inserePluviometro(p2);
        beta.inserePluviometro(p3);
    }
}
