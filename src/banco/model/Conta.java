package banco.model;

public class Conta {

    private int numeroConta;
    private String nomeTitular;
    private double saldo;

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        saldo - +valor;

    }
    public double getSaldo()  {
        return saldo;
    }
    public String getNomeTitular(){
        return nomeTitular;
    }
    public int getNumeroConta(){
        return numeroConta;
    }





}
