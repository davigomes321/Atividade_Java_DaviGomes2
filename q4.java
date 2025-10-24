public class q4 {
    public static void main(String[] args) {
        double salarioHora = 15.00;
        int horasTrabalhadas = 160;
        double salarioBruto = salarioHora * horasTrabalhadas;
        
        double impostoRenda = salarioBruto * 0.11;
        double inss = salarioBruto * 0.08;
        double sindicato = salarioBruto * 0.05;
        
        double salarioLiquido = salarioBruto - (impostoRenda + inss + sindicato);
        
        System.out.println("Salário Bruto: " + salarioBruto);
        System.out.println("INSS: " + inss);
        System.out.println("Imposto de Renda: " + impostoRenda);
        System.out.println("Sindicato: " + sindicato);
        System.out.println("Salário Líquido: " + salarioLiquido);
    }
}
