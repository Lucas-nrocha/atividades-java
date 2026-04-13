import java.util.Scanner;

public class at12 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int totalKm = 0;
        int totalLitros = 0;

        while(true){
            System.out.print("Km dirigidos (ou -1 para sair): ");
            int km = scanner.nextInt();
            if(km == -1) break;

            System.out.print("Litros consumidos: ");
            int litros = scanner.nextInt();
            double consumo = (double) km / litros;
            System.out.printf("Consumo deste tanque: %.2f km/l\n", consumo);

            totalKm += km;
            totalLitros += litros;

            System.out.println("Quilometragem total: " + totalKm);
            System.out.println("Total de litros: " + totalLitros);
        }
    }
}
