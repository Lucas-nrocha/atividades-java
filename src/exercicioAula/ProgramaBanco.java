package exercicioAula;

public class ProgramaBanco {
    public static void main(String[] args){
        Cliente c1 = new Cliente();
        c1.nome = "Lucas Rocha";
        c1.cpf = "123.456.789-00";
        c1.endereco = "Rua haddock lobo, 1307, São Paulo";
        c1.anoNascimento = "2005";

        ContaCorrente conta = new ContaCorrente();
        conta.numero = "1010x";
        conta.tipo = "PJ";
        conta.primeiroTitular = c1;
        conta.saldo = 500.0;
        conta.limiteTotal = 1000;

        conta.credito(200.0);
        conta.debito(1000.0);

        conta.resultado();
    }

}
