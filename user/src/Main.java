//Cadastro de Alunos
//1.Perguntar professor qnts alunos serão cadastrados. usando Scanner
//2.Criar um array de String para os nomes e um array de double para medias, com tamanho igual ao total informado
//3.para cada aluno, usando um for
//  Ler o nome do aluno
//  ler 3 notas do aluno
//  Calcular e guardar a media das 3 notas
// 4. ao final imprimir uma lista com o nome e media de cada aluno
import java.util.Scanner;

void main() {
    Scanner leitor = new Scanner(System.in);
    System.out.print("Digite qnts alunos serão cadastrados: ");
    int n_alunos = leitor.nextInt();
    leitor.nextLine();
    String[] nomes = new String[n_alunos];
    double[] medias = new double[n_alunos];

    for (int i = 0; i < n_alunos; i++) {
        System.out.print("....................................... \n");
        int[] soma = new int[3];
        System.out.print("Digite o nome do aluno: ");
        nomes[i] = leitor.nextLine();

        System.out.print("\n ------------------------- \n");
        System.out.print("Digite a nota do aluno: ");
        soma[0] = leitor.nextInt();

        System.out.print("\n ------------------------- \n");
        System.out.print("Digite a nota do aluno: ");
        soma[1] = leitor.nextInt();

        System.out.print("\n ------------------------- \n");
        System.out.print("Digite a nota do aluno: ");
        soma[2] = leitor.nextInt();
        leitor.nextLine();

        medias[i] = (soma[0] + soma[1] + soma[2]) / 3.0;

    }

    for (int i=0; i< n_alunos; i++) {
        IO.println(String.format("O nome do aluno é: "+ nomes[i]));
        IO.println(String.format("A media desse aluno: "+ medias[i]));
        System.out.print("\n ================================================= \n");
    }
}
