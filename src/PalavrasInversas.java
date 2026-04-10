import java.util.Scanner;

public class PalavrasInversas {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma palavra: ");
        String palavra = scanner.next();
        String invertida = "";

        for(int i = palavra.length() - 1; i >= 0; i--){
            invertida += palavra.charAt(i);
        }

        if (palavra.equals(invertida)) {
            System.out.println("É um palindromo!");
        }else{
            System.out.println("Não é um palindromo!");
        }
    }
}
