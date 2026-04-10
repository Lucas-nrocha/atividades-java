import java.util.Scanner;

public class Impares {
        public static void main(String[] args){
            float produto = 1.0f;
            for(int i = 15; i <= 30; i++){
                if(i % 2 != 0){
                    produto = produto * i;
                }
                System.out.println("O produto dos ímpares é: " + produto);
            }
        }
}
