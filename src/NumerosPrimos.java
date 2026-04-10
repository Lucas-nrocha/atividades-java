import java.util.Scanner;

public class NumerosPrimos {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número inteiro: ");
        int limite = scanner.nextInt();

        System.out.println("Números primos menores que " + limite + ":");

        for(int i = 2; i < limite; i++) {
            boolean primo = true;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                System.out.println(i + "");
            }
        }
    }
}
