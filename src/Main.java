import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro valor:");
        double n1 = scanner.nextDouble();
        System.out.println("Digite o segundo valor:");
        double n2 = scanner.nextDouble();

        if(n1 > n2){
            System.out.println("O maior é: " + n1);
        }else{
            System.out.println("O maior é: " + n2);
        }
    }
}