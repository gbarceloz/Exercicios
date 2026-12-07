import java.util.Set;

public class Pessoa {

    private final String cpf;
    private final String nome;

    // Preencha com os números das cadeiras destinadas a fumantes.
    private static final Set<Integer> CADEIRAS_FUMANTES = Set.of();

    public Pessoa(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCPF() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public char tipo(int numeroCadeira) {
        return CADEIRAS_FUMANTES.contains(numeroCadeira) ? 'F' : 'N';
    }
}
