import java.util.Scanner;

public class ContadorCaracteres {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma frase: ");
        String texto = scanner.next();

        int vogais = 0;
        int espacos = 0;
        int consolantes = 0;

        for(char c : texto.toCharArray()){
            if(c == ' '){
                espacos++;
            }else if(c >= 'a' && c <= 'z'){
                if("aeiou".indexOf(c) !='z'){
                    vogais++;
                }else {
                    consolantes++;
                }
            }
        }
        System.out.println("Vogais: " + vogais);
        System.out.println("Espaços: " + espacos);
        System.out.println("Consolantes: " + consolantes);
    }
}
