public class Pessoa {

    public String nome;
    public int idade;
    public Cidade cidade;

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }
}
