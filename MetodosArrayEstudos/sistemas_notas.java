
import java.util.Scanner;

public class sistemas_notas {
    public static void cadastrar(String[]nome,String [] disciplina,int index, Scanner sc){
        sc.nextLine();
        System.out.println("digite seu nome: ");
        nome[index]=sc.nextLine();
        System.out.println("digite a disciplina: ");
        disciplina[index] = sc.nextLine();
}
    

    public static void notas(double [] notas,Scanner sc, int index){
        int base = index * 3;
        System.out.println("digite sua primeira nota: ");
        notas[base]=sc.nextDouble();
        System.out.println("digite sua segunda nota: ");
        notas[base+1]=sc.nextDouble();
        System.out.println("digite sua terceira nota: ");
        notas[base+2]=sc.nextDouble();
        
    }

    public static double media(double [] notas, int index){
        int base = index * 3;
        double media=(notas[base]+notas[base+1]+notas[base+2])/3;
        return media;
    }

    public static void listar_alunos(String []nomes,int total){
        System.out.println("========lista de alunos============");
        for(int i=0;i<total;i++){
            System.out.println(i+" - "+nomes[i]);
        }
    }

    public static void exibir(String nome, double media){
        System.out.println("nome: "+ nome);
        System.out.println("média: "+ media);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String nome[]=new String[10];
        String disciplina[]=new String[10];
        double notas[]= new double[30];
        double media[]=new double[10];
        int index=0;
        int opc;
       

        do {
            System.out.println("1-cadastrar");
            System.out.println("2-informar notas(3)");
            System.out.println("3-calcular média");
            System.out.println("4-exibir situação");
            System.out.println("0-sair");
            System.out.println("informe a opção desejada: ");
            opc=sc.nextInt();

            if(opc == 0){
                break;
            }

            switch (opc) {
                case 1:
                    cadastrar(nome, disciplina, index, sc);
                    index++;
                    break;
                case 2:
                   listar_alunos(nome, index);
                   System.out.println("digite o index desejado: ");
                   int i= sc.nextInt();
                   if(i>=0 && i<index){
                        notas(notas, sc, i);
                   }
                   break;
                case 3:
                    listar_alunos(nome, index);
                    System.out.println("digite o index desejado: ");
                    int j=sc.nextInt();
                    if(j>=0 && j<index){
                        media[j]=media(notas, j);
                        System.out.println("a média é de: "+ media[j]);
                    }
                    break;
                case 4: 
                    listar_alunos(nome, index);
                    System.out.println("informe a opção desejada: ");

                    int f=sc.nextInt();
                    if(f>=0 && f < index){
                        exibir(nome[f], media[f]);
                    }
                    break;

             
            }

        } while (true);
    }
}
