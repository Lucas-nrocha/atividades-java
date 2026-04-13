package exercicioAula;

public class ContaCorrente {
    String numero;
    String tipo;
    Cliente primeiroTitular;
    Cliente segundoTitular;
    double saldo;
    double limiteTotal;

    public void credito(double valor){
        this.saldo += valor;
    }

    public void debito(double valor){
        this.saldo -= valor;
    }

    public boolean estaDevendo(){
        return this.saldo < 0;
    }

    public void resultado() {
        System.out.println("RESUMO DA CONTA");
        System.out.println("Número: " + this.numero);
        System.out.println("Tipo de conta: " + this.tipo);
        System.out.println("Titular 1: " + this.primeiroTitular.nome);

        if(this.segundoTitular != null){
            System.out.println("Titular 2: " + this.segundoTitular.nome);
        }

        System.out.println("Saldo atual: R$" + this.saldo);
        System.out.println("Limite total: R$" + this.limiteTotal);
        System.out.println("Limite disponível: R$" + (this.limiteTotal + this.saldo));

        if(estaDevendo()){
            System.out.println("AVISO: Procure o seu gerente!");
        }
    }

}
