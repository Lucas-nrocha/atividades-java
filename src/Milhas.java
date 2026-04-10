import java.util.Scanner;

public class Milhas {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Distância em milhas: ");

        double milhas = scanner.nextDouble();

        double km = milhas * 1.609;
        System.out.println("Resultado: " + km + "km");
    }
}
