import com.orientacaoobjetos.entity.Aluno;

import java.util.Scanner;

public class CadastroAlunos {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos alunos deseja cadastrar? ");
        int quantidadeAlunos = scanner.nextInt();

        System.out.print("Quantas provas cada aluno realizou? ");
        int quantidadeNotas = scanner.nextInt();

        scanner.nextLine();

        Aluno[] alunos = new Aluno[quantidadeAlunos];

        for (int i = 0; i < quantidadeAlunos; i++) {

            System.out.println("\n===== Cadastro do Aluno " + (i + 1) + " =====");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            scanner.nextLine();

            alunos[i] = new Aluno(nome, idade, quantidadeNotas);

            for (int j = 0; j < quantidadeNotas; j++) {

                double nota;

                do {

                    System.out.print("Nota " + (j + 1) + ": ");
                    nota = scanner.nextDouble();

                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                    }

                } while (nota < 0 || nota > 10);

                alunos[i].setNota(j, nota);

            }

            scanner.nextLine();
        }

        System.out.println("\n========== RESULTADO ==========");

        for (Aluno aluno : alunos) {

            System.out.println("\nAluno: " + aluno.getNome());
            System.out.println("Idade: " + aluno.getIdade());

            System.out.print("Notas: ");

            for (double nota : aluno.getNotas()) {
                System.out.print(nota + " ");
            }

            System.out.printf("\nMédia: %.2f%n", aluno.calcularMedia());

        }

        scanner.close();
    }
}