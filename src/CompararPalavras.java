import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class CompararPalavras {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Palavra 1:" );
        String p1 = scanner.next();
        System.out.println("Palavra 2: ");
        String p2 = scanner.next();

        System.out.println("\nOrdem alfabética:");
        if(p1.compareTo(p2) <= 0) {
            System.out.println(p1 + ", " + p2);
        }else {
            System.out.println(p2 + ", " + p1);
        }

        if(p1.length() > p2.length()) {
            System.out.println("A maior palavra é: " + p1);
        }else if(p2.length() > p1.length()){
            System.out.println("A maior palavra é: " + p2);
        }
        else{
            System.out.println("Ambas têm o mesmo tamanho");
        }
    }
}
