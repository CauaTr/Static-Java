public class ContaBancaria {
    private String titular;
    private double saldo;
    static double taxa = 0.02;

    ContaBancaria(){}
    ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    void depositar(double valor){
        saldo += valor;
    }

    void sacar(double valor){
        saldo -= valor;
    }

    void aplicarTaxa(){
        saldo -= saldo * taxa;
    }

    static void alterarTaxa(double novaTaxa){
        taxa = novaTaxa;
    }

    void exibirDados(){
        System.out.println("Títular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Taxa atual: " + taxa);
    }

    public void setTitular(String titular){
        if (titular.isEmpty()) {
            return;
        }
        this.titular = titular;
    }

    public String getTitular(){
        return titular;
    }
}
