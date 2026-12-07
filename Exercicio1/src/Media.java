public class Media {

    private String Matricula;
    private String nome;
    private double nota1;
    private double nota2;
    private double notaTrabalho;



    void RetornaMedia(){
        double calcularMedia = (nota1 + nota2 + notaTrabalho) / 2;
        System.out.println("Aluno: " + nome);
        System.out.println("Media: " + calcularMedia);

        if (calcularMedia >= 6){
            System.out.println("Parabens, voce foi aprovado!");
        }
        else {
            System.out.println("Media não atingidda, reprovado");
        }
    }

    public Media(String matricula, String nome, double nota1, double nota2, double notaTrabalho) {
        this.Matricula = matricula;
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.notaTrabalho = notaTrabalho;
    }

    public String getMatricula() {
        return Matricula;
    }

    public void setMatricula(String matricula) {
        Matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNotaTrabalho() {
        return notaTrabalho;
    }

    public void setNotaTrabalho(double notaTrabalho) {
        this.notaTrabalho = notaTrabalho;
    }
}
