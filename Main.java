import java.util.ArrayList;

class Professor {
    String nome;
    int anosExperiencia;

    public Professor(String nome, int anosExperiencia) {
        this.nome = nome;
        this.anosExperiencia = anosExperiencia;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Professor> professores = new ArrayList<>();
        professores.add(new Professor("Maria Souza", 15));
        professores.add(new Professor("João Silva", 8));
        professores.add(new Professor("Ana Santos", 22));
        professores.add(new Professor("Pedro Oliveira", 5));
        professores.add(new Professor("Carla Lima", 11));

        System.out.println("Professores com mais de 10 anos de experiência:");
        double somaExperiencia = 0;
        int contador = 0;

        for (Professor professor : professores) {
            if (professor.anosExperiencia > 10) {
                System.out.println("- " + professor.nome + " (" + professor.anosExperiencia + " anos)");
            }
            somaExperiencia += professor.anosExperiencia;
            contador++;
        }

        double mediaExperiencia = somaExperiencia / contador;
        System.out.printf("\nMédia de anos de experiência: %.2f anos\n", mediaExperiencia);
    }
}