
import java.util.ArrayList;
import java.util.List;

public class ControleCaminhoes extends Controle {

    public static void selecionaCaminhao() {

        List<Caminhao> caminhoes = new ArrayList<>();

        while (true) {

            System.out.println("Digite o tipo do caminhão (Alfa/Beta/Fim):");

            String tipo = leString().trim();

            if (tipo.equalsIgnoreCase("Fim")) {
                break;
            }

            System.out.println("Digite a quantidade de pluviômetros:");

            int quantidade = leInteito();

            if (quantidade < 0) {
                System.out.println("Quantidade inválida.");
                continue;
            }

            Caminhao caminhao;

            if (tipo.equalsIgnoreCase("Alfa")) {

                caminhao = new CaminhaoAlfa(quantidade);

            } else if (tipo.equalsIgnoreCase("Beta")) {

                caminhao = new CaminhaoBeta(quantidade);

            } else {

                System.out.println("Tipo de caminhão inválido.");
                continue;
            }

            for (int i = 0; i < quantidade; i++) {

                System.out.println(
                        "Digite o tipo do pluviômetro " + (i + 1) + ":"
                );

                String tipoPluviometro = leString().trim();

                Pluviometro pluviometro =
                        new Pluviometro(tipoPluviometro);

                caminhao.inserePluviometro(pluviometro);
            }

            caminhoes.add(caminhao);
        }

        if (caminhoes.isEmpty()) {

            System.out.println("Nenhum caminhão foi informado.");
            return;
        }

        Caminhao melhor = caminhoes.get(0);

        for (Caminhao caminhao : caminhoes) {

            if (caminhao.getCapacidadeTotal()
                    > melhor.getCapacidadeTotal()) {

                melhor = caminhao;
            }
        }

        System.out.println("\n===== CAMINHÃO MAIS APTO =====");

        System.out.println("Tipo: " + melhor.getTipo());

        System.out.println(
                "Capacidade total: " + melhor.getCapacidadeTotal() + " ml"
        );

        System.out.println("Pluviômetros transportados:");

        for (Pluviometro p : melhor.getPluviometros()) {

            System.out.println(
                    "Tipo: " + p.getTipo()
                            + " | Capacidade: " + p.getCapacidade() + " ml"
            );
        }
    }
}
