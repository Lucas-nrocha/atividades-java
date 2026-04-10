import java.util.Scanner;

public class PI {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informa o raio: ");

        double raio = scanner.nextDouble();
        double area = Math.PI * Math.pow(raio, 2);

        System.out.println("Área arredondada: " + Math.round(area));
    }
}
