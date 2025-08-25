import java.util.ArrayList;
import java.util.List;

class Medicamento {
    String nome;
    double preco;
    
    public Medicamento(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return "Medicamento{" +
               "nome='" + nome + '\'' +
               ", preco=" + preco +
               '}';
    }
}

public class Main {
    public static void main(String[] args) {
        // 1. Crie uma lista de medicamentos
        List<Medicamento> listaMedicamentos = new ArrayList<>();
        listaMedicamentos.add(new Medicamento("Paracetamol", 50.50));
        listaMedicamentos.add(new Medicamento("Amoxicilina", 120.00));
        listaMedicamentos.add(new Medicamento("Dipirona", 30.75));
        listaMedicamentos.add(new Medicamento("Insulina", 250.90));
        listaMedicamentos.add(new Medicamento("Omeoprazol", 80.00));

        System.out.println("--- Medicamentos com Preço Acima de R$ 100,00 ---");
        // 2. Mostre apenas medicamentos com valor acima de 100
        for (Medicamento med : listaMedicamentos) {
            if (med.getPreco() > 100) {
                System.out.println(med);
            }
        }

        System.out.println("\n--- Cálculo da Média de Preços ---");
        // 3. Calcule a média de preços
        double somaPrecos = 0;
        if (!listaMedicamentos.isEmpty()) {
            for (Medicamento med : listaMedicamentos) {
                somaPrecos += med.getPreco();
            }
            double mediaPrecos = somaPrecos / listaMedicamentos.size();
            System.out.println("A média de preços de todos os medicamentos é: R$ " + String.format("%.2f", mediaPrecos));
        } else {
            System.out.println("Não há medicamentos na lista para calcular a média.");
        }
    }
}
