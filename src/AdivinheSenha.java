import java.util.Scanner;
public class AdivinheSenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int senhaCorreta = 31427;
        System.out.println("---Adivinhe a senha---");

        System.out.println("Digite a senha: ");
        int tentativa = scanner.nextInt();

        do {
            System.out.println("Tente novamente: ");
            tentativa = scanner.nextInt();
        }while (tentativa != senhaCorreta  );

        System.out.println("--- Acertou! ---");
    }
}
