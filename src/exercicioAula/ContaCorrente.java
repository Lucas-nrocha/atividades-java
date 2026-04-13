package exercicioAula;

public class ContaCorrente {
    String numero;
    String tipo;
    Cliente primeiroTitular;
    Cliente segundoTitular;
    double saldo;
    double limiteTotal;

    public ContaCorrente() {
    }

    public ContaCorrente(String numero, String tipo, Cliente primeiroTitular, Cliente segundoTitular, double saldo, double limiteTotal) {
        this.numero = numero;
        this.tipo = tipo;
        this.primeiroTitular = primeiroTitular;
        this.segundoTitular = segundoTitular;
        this.saldo = saldo;
        this.limiteTotal = limiteTotal;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Cliente getPrimeiroTitular() {
        return primeiroTitular;
    }

    public void setPrimeiroTitular(Cliente primeiroTitular) {
        this.primeiroTitular = primeiroTitular;
    }

    public Cliente getSegundoTitular() {
        return segundoTitular;
    }

    public void setSegundoTitular(Cliente segundoTitular) {
        this.segundoTitular = segundoTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimiteTotal() {
        return limiteTotal;
    }

    public void setLimiteTotal(double limiteTotal) {
        this.limiteTotal = limiteTotal;
    }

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
