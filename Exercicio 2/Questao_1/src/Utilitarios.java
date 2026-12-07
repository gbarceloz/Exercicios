public class Utilitarios {

    public static void duplica(Repositorio A, Repositorio B) {

        Pessoa pessoa = A.primeiro();

        while (pessoa != null) {

            Pessoa copia = new Pessoa(
                    pessoa.getCPF(),
                    pessoa.getNome()
            );

            B.guarda(copia);

            pessoa = A.proximo();
        }
    }

    public static void diferenca(
            Repositorio A,
            Repositorio B,
            Repositorio C) {

        Pessoa pessoa = A.primeiro();

        while (pessoa != null) {

            if (B.recupera(pessoa.getCPF()) == null) {

                Pessoa copia = new Pessoa(
                        pessoa.getCPF(),
                        pessoa.getNome()
                );

                C.guarda(copia);
            }

            pessoa = A.proximo();
        }
    }
}
