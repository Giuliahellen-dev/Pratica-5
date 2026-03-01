import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        String nome1, nome2;
        int idade1, idade2;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome 1:");
        nome1 = scanner.nextLine();
        
        System.out.println("Digite a idade 1:");
        idade1 = scanner.nextInt();

        scanner.nextLine(); 

        System.out.println("Digite o nome 2:");
        nome2 = scanner.nextLine();
        
        System.out.println("Digite a idade 2:");
        idade2 = scanner.nextInt();

        System.out.printf("Nome1: %s, Idade1: %d%n", nome1, idade1);
        System.out.printf("Nome2: %s, Idade2: %d%n", nome2, idade2);

        scanner.close();
    }
}
