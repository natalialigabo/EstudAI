
import java.util.HashMap;
import java.util.Map;

public class EstudAI {

    public static void main(String[] args) {
        // Dados reais do ENEM 2025 (Input)
        Map<String, Double> notasEnem = new HashMap<>();
        notasEnem.put("Natureza", 611.0);
        notasEnem.put("Humanas", 627.6);
        notasEnem.put("Linguagens", 637.9);
        notasEnem.put("Matematica", 685.4);
        notasEnem.put("Redacao", 760.0);

        calcularRotina(notasEnem);
    }

    public static void calcularRotina(Map<String, Double> notas) {
        System.out.println("--- 🤖 DIAGNÓSTICO ESTUDA.AI ---");

        // Encontrar a "Dor" (Menor nota define o teto de prioridade)
        // O algoritmo inverte a nota: quanto menor a nota, maior o peso.

        notas.forEach((materia, nota) -> {
            double prioridade = (1000 - nota) / 10;

            String status;
            if (prioridade > 38) status = "🔴 CRÍTICO (Foco Total)";
            else if (prioridade > 35) status = "🟠 ATENÇÃO";
            else status = "🟢 MANUTENÇÃO";

            System.out.printf("Matéria: %-12s | Nota: %.1f | Prioridade: %.1f | Status: %s%n",
                    materia, nota, prioridade, status);
        });
        double notaNaturezaGlobal = 611.0; //

        System.out.println("Ajustando foco para Química e Física...");

        double pesoExatas = 1.5;

        System.out.println("Peso para Física/Química: " + pesoExatas);
    }
}