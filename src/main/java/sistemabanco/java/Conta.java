package sistemabanco.java;

import javax.swing.JOptionPane;

public class Conta {
    private int Numero;
    private String Titular;
    private double Saldo;

    public Conta(int Numero, String Titular) {
        this.Numero = Numero;
        this.Titular = Titular;
        this.Saldo = 0.0;   
    }

    public int getNumero() {
        return Numero;
    }
    public String getTitular() {
        return Titular;
    }
    public double getSaldo() {
        return Saldo;
    }
    
        public void depositar(double valor){
        if (valor > 0){
            this.Saldo += valor;
        }
        else {
            JOptionPane.showMessageDialog(
    null,
    "Valor invalido!",
    "Depositar",
    JOptionPane.INFORMATION_MESSAGE
);
        }
     }
        
     public boolean sacar(double valor) {
       if (valor > 0 && valor <= this.Saldo){
           this.Saldo -= valor;
           return true;
        }
        else {
      JOptionPane.showMessageDialog(
    null,
    "Saldo insuficiente!",
    "Sacar",
    JOptionPane.INFORMATION_MESSAGE
);
         return false;
        }
    }
     
      public void exibirSaldo(){
             JOptionPane.showMessageDialog(
    null,
    "Conta:  "+ Numero + " - " + Titular + " | Saldo: R$ " + Saldo,
    "ExibirSaldo",
    JOptionPane.INFORMATION_MESSAGE
            );
        }
}