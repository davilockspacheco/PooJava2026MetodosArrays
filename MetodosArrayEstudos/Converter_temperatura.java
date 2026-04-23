
import java.util.Scanner;
public class Converter_temperatura {

    public static double Celsius_para_Fahrenheit(double a){
        double total = a * 1.8 + 32;
        return total;
    }
    public static double  Fahrenheit_para_Celsius(double b){
        return (b - 32) * 5 / 9;
    }
    public  static double Fahrenheit_para_Kelvin(double a){
        return  (a-32)*5 /9 + 273.15; 
    }
     public  static double Kelvin_para_Fahrenheit( double b){
        return (b - 273.15) * (9.0 / 5.0) + 32;
     }
     public static  double Celsius_para_Kelvin(double a){
        return a+273.15;
     }

     public static double kelvin_para_Celsius(double a ){
        return a-273.15;
     }

     public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        int opcao = 0;
        double temperatura = 0;
        System.out.println("==========menu===========");
        System.out.println("1-celsiu para Fahrenheit");
        System.out.println("2-Fahrenheit para celsius");
        System.out.println("3-Fahrenheit para Kelvin");
        System.out.println("4-Kelvin para Fahrenheit ");
        System.out.println("5-Celsius para Kelvin");
        System.out.println("6-kelvin para celsius");

        System.out.println("digite a opção desejada: ");
        opcao=entrada.nextInt();

        switch (opcao) {
            case 1 :
                System.out.println("digite a temperatura em celsius");
                temperatura = entrada.nextDouble();
                System.out.println("a temperatura convertida para Fahrenheit é : "+ Celsius_para_Fahrenheit(temperatura));
                break;
            case 2: 
                System.out.println("digite a temperatura em Fahrenheit");
                temperatura = entrada.nextDouble();
                System.out.println("a temperatura convertida para Celsius é : "+ Fahrenheit_para_Celsius(temperatura));
                break;
            case 3: 
                System.out.println("digite a temperatura em Fahrenheit");
                temperatura=entrada.nextDouble();
                System.out.println("a temperatura convertida para Kelvin é : "+ Fahrenheit_para_Kelvin(temperatura));
                break;
            case 4: 
                System.out.println("digite a temperatura em Kelvin");
                temperatura=entrada.nextDouble();
                System.out.println("a temperatura convertida para Kelvin é : "+ Kelvin_para_Fahrenheit(temperatura));
                break;
            case 5: 
                System.out.println("digite a temperatura em Celsius");
                temperatura=entrada.nextDouble();
                System.out.println("a temperatura convertida para Kelvin é : "+ Celsius_para_Kelvin(temperatura));
                break;
            case 6: 
                System.out.println("digite a temperatura em Kelvin");
                temperatura=entrada.nextDouble();
                System.out.println("a temperatura convertida para Cels1ius é : "+ kelvin_para_Celsius(temperatura));
                break;
        }
        entrada.close();
     }
}
