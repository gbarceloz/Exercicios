import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RepositorioLista implements Repositorio {

    private final List<Pessoa> pessoas = new ArrayList<>();
    private int posicaoAtual = -1;

    @Override
    public void guarda(Pessoa pessoa) {
        pessoas.add(Objects.requireNonNull(pessoa));
    }

    @Override
    public Pessoa recupera(String cpf) {

        for (Pessoa pessoa : pessoas) {
            if (Objects.equals(pessoa.getCPF(), cpf)) {
                return pessoa;
            }
        }

        return null;
    }

    @Override
    public Pessoa primeiro() {

        if (pessoas.isEmpty()) {
            posicaoAtual = -1;
            return null;
        }

        posicaoAtual = 0;

        return pessoas.get(posicaoAtual);
    }

    @Override
    public Pessoa proximo() {

        if (posicaoAtual < 0 || posicaoAtual >= pessoas.size() - 1) {
            posicaoAtual = pessoas.size();
            return null;
        }

        posicaoAtual++;

        return pessoas.get(posicaoAtual);
    }
}
