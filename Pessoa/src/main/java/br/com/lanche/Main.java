package br.com.lanche;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            PessoaFactory pessoaFactory = new PessoaFactory();

            Pessoa pessoa1 = pessoaFactory.createPessoa("jefte", 78);
        Pessoa pessoa2 = pessoaFactory.createPessoa("gabriel", 21);
        Pessoa pessoa3 = pessoaFactory.createPessoa("maria", 23);
        System.out.println(pessoa1.getNome());
        System.out.println(pessoa2.getNome());
        System.out.println(pessoa1.getId());
        System.out.println(pessoa2.getId());

    }
}