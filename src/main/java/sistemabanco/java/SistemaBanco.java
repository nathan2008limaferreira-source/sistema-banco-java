package sistemabanco.java;

import javax.swing.JOptionPane;

public class SistemaBanco {

    public static void main(String[] args) {
        ContaCorrente CC = new ContaCorrente(15.00,1,"ANA");
        ContaPoupanca CP = new ContaPoupanca(0.01,2,"BRUNO");

        CC.depositar(100.00);
        CP.depositar(100.00);

        CC.exibirSaldo();
        CP.exibirSaldo();

        CC.sacar(500.00);
        CP.depositar(-10.00);
        
        CC.fecharMes();
        CP.fecharMes();
     
        CC.exibirSaldo();
        CP.exibirSaldo();
    }
}