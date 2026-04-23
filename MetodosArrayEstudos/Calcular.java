
import java.util.Scanner;

public class Calcular{

    //tudo vem antes do metodo main

    public  static  int Somar(int a, int b){
        return a + b;
    }

    public static  int diminuir(int a, int b){
        return a-b;
    }

    public static  int multiplicar(int a, int b){
        return a*b;
    }

    public static int dividir(int a , int b){
        if(b==0){
            return 0;
        }
        return a/b;
    }


    public static void main(String[] args) {
       Scanner entrada=new Scanner(System.in);
        int opcao=0;
       do{
        System.out.println("=======menu========");
        System.out.println("0-sair");
        System.out.println("1-somar");
        System.out.println("2-diminuir");
        System.out.println("3-multiplicar");
        System.out.println("4-dividir");
        System.out.println("digite a opção desejada: ");
        
        opcao=entrada.nextInt();

        if(opcao==0){
            break;
        }

        System.out.println("digite o numero 1: ");
        int n1=entrada.nextInt();

        System.out.println("digite o número 2: ");
        int n2=entrada.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("a soma dos valores é de: "+ Somar(n1, n2));
                break;
            case 2: 
                System.out.println("a subtração dos valores é de: "+ diminuir(n1, n2));
           break;
            case 3: 
                System.out.println("a multiplicação dos valores é de: "+ multiplicar(n2, n2));
           break;
            case 4: 
                System.out.println("a divisão dos valores é de: "+ dividir(n2, n2));
           break;
        }
       }while (true);
   
           
       





       

    }
}