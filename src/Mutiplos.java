public class Mutiplos {
    public  static void main(String[] args){
        for(int i = 1; i <= 100; i++){
            if(i % 3 == 0){
                double resultado = (double) i / 2;
                System.out.println(i + " divido por 2  = " + resultado);
            }
        }
    }
}
