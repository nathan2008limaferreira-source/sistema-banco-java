package sistemabanco.java;

import javax.swing.JOptionPane;

public class ContaPoupanca extends Conta implements FechamentoMensal {
    private double TaxaJuros;

    public ContaPoupanca(double TaxaJuros, int Numero, String Titular) {
        super(Numero, Titular);
        this.TaxaJuros = TaxaJuros;
    }
    
    public void AplicarJuros(){
        double juros = getSaldo() * TaxaJuros;
        depositar(juros);
        JOptionPane.showMessageDialog(
    null,
    "Juros de R$ " + String.format("%.2f", juros) + " aplicados na conta " + getNumero(),
    "Aplicar Juros",
    JOptionPane.INFORMATION_MESSAGE
);
        System.out.println("Juros de R$ " + String.format("%.2f", juros) + " aplicados na conta " + getNumero());
    }
       @Override
    public void fecharMes() {
        AplicarJuros();
    }
}