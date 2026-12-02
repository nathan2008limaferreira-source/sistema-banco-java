package sistemabanco.java;

import javax.swing.JOptionPane;

public class ContaCorrente extends Conta implements FechamentoMensal{
    private double TaxaManutencao;

    public ContaCorrente(double TaxaManutencao, int Numero, String Titular) {
        super(Numero, Titular);
        this.TaxaManutencao = TaxaManutencao;
    }
     public void cobrarManutencao() {
        if (sacar(TaxaManutencao)) {
            JOptionPane.showMessageDialog(
    null,
    "Manutenção de R$ " + String.format("%.2f", TaxaManutencao) + " cobrada da conta " + getNumero(),
    "Cobrar Manutenção",
    JOptionPane.INFORMATION_MESSAGE
);
        }    
    }
    @Override
    public void fecharMes() {
        cobrarManutencao();
    }
}