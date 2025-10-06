// filepath: [CalculadoraIMC.java](http-vscodecontentref--0)
import javax.swing.JOptionPane;

public class CalculadoraIMC {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Digite seu nome:");

        double peso = 0;
        while (true) {
            try {
                String pesoStr = JOptionPane.showInputDialog("Digite seu peso (em kg):");
                peso = Double.parseDouble(pesoStr);
                break; // Sai do loop se a conversão for bem-sucedida
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, digite um número válido para o peso.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
            }
        }

        double altura = 0;
        while (true) {
            try {
                String alturaStr = JOptionPane.showInputDialog("Digite sua altura (em metros):");
                altura = Double.parseDouble(alturaStr);
                break; // Sai do loop se a conversão for bem-sucedida
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, digite um número válido para a altura.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Cria um objeto Pessoa
        Pessoa pessoa = new Pessoa(nome, peso, altura);

        // Cálculo do IMC usando a classe IMC e os dados da pessoa
        double imc = IMC.calcular(pessoa.getPeso(), pessoa.getAltura());

        // Classificação e explicação de acordo com a OMS usando a classe IMC
        String classificacao = IMC.classificar(imc);
        String explicacao = IMC.explicar(imc);

        // Exibe o resultado do IMC com JOptionPane
        String mensagem = String.format("Olá, %s!%nSeu IMC é: %.2f%nClassificação: %s%n%n%s", pessoa.getNome(), imc, classificacao, explicacao);
        JOptionPane.showMessageDialog(null, mensagem);
    }
}
