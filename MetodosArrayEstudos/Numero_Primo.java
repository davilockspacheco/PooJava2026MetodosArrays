
import java.util.Scanner;

public class Numero_Primo {
    public  static boolean  primo(int n){
        if (n<=1){
            return false;
        }
        for (int i = 2; i <= n/2; i++) {
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        System.out.println("digite algum número inteiro: ");
        int numero=entrada.nextInt();
        if(primo(numero)){
            System.out.println("o número "+ numero + " é primo");
        }else{
            System.out.println("o número "+ numero+ " não é primo");
        }

        entrada.close();
    }
}
