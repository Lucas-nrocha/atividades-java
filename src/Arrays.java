import java.util.Scanner;

public class Arrays {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String[] dias = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sabado", "Domingo"};

        System.out.println("Digite um número de 1 a 7: ");
        int num = scanner.nextInt();
        if(num >= 1 && num <= 7){
            System.out.println("Dia: " + dias[num - 1]);
        }else {
            System.out.println("Número inválido!");
        }
    }
}
