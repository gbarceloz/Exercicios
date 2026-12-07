public class Pluviometro {

    protected String tipo;

    public Pluviometro(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPeso() {
        // Implementar conforme o tipo
        return 0;
    }

    public int getCapacidade() {
        // Implementar conforme o tipo
        return 0;
    }
}