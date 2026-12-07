public class Main {

    public static void main(String[] args) {

        Repositorio A = new RepositorioLista();
        Repositorio B = new RepositorioLista();
        Repositorio C = new RepositorioLista();

        A.guarda(new Pessoa("111", "Gabriel"));
        A.guarda(new Pessoa("222", "João"));
        A.guarda(new Pessoa("333", "Maria"));

        B.guarda(new Pessoa("111", "Gabriel"));
        B.guarda(new Pessoa("333", "Maria"));

        Utilitarios.diferenca(A, B, C);

        Pessoa pessoa = C.primeiro();

        while (pessoa != null) {
            System.out.println(pessoa.getNome());
            pessoa = C.proximo();
        }
    }
}
