
import java.util.Scanner;

public class comissao {
    public static void cadastrar(String[] nomes,double total_vendas, int index, Scanner sc){
        System.out.print("digite seu nome: ");
        nomes[index]=sc.nextLine();
        System.out.print("digite o valor total das suas vendas: ");
        total_vendas=sc.nextDouble();
    }
    public static double calcular_comissao(double total_vendas){
        return total_vendas*0.10;
    }
    public static void listar_funcionarios(String[]nomes,int total){
        for(int i=0;i<total;i++){
            System.out.println(i+ " - "+nomes[i]);
        }
    }
    public static void exibir_funcionarios(String nomes,double calcular_comissao){
        System.out.println("nome: "+ nomes);
        System.out.println("comissão: "+ calcular_comissao);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String nomes[]=new String[10];
        double vendas[]=new double[10];
        double comissoes[]=new double[10];
        int index=0;
        int opc;

        do {
            System.out.println("1-cadastrar");
            System.out.println("2-calcular comissão");
            System.out.println("3-exibir dados");
            System.out.println("0-sair");
            System.out.println("informe a opção desejada: ");
            opc=sc.nextInt();
            sc.nextLine();


            switch(opc){
                case 1: 
                    cadastrar(nomes, index, index, sc);
                    index++;
                    break;
                case 2:
                    listar_funcionarios(nomes, index);
                    System.out.println("digite o index desejado: ");
                    int i=sc.nextInt();
                    if(i>=0 && i<index){
                        comissoes[i]=calcular_comissao(vendas[i]);
                        System.out.println("comissões calculadas!!");
                    }
                    break;
                case 3: 
                listar_funcionarios(nomes, index);
                System.out.println("digite o index desejado: ");
                int j=sc.nextInt();
                if(j>=0 && j<index){
                    exibir_funcionarios(nomes[j],comissoes[j]);
                }
            }
        }while (true);
        
    }
}
