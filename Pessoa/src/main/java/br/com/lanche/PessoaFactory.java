package br.com.lanche;

public class PessoaFactory {
    private int id = 0;

    public Pessoa createPessoa(String nome, int idade) {
        Pessoa pessoa = new Pessoa(id, nome, idade);
        id++;
        return pessoa;
    }
}
