
import java.util.Scanner;

public class SistemaProdutos {
	public static void cadastrar(String nomes[],int index,Scanner sc) {
		System.out.println("digite o nome do produto: ");
		nomes[index]=sc.nextLine();
	}
	public static double valorTotal(Scanner sc) {
		System.out.println("digite a quantidade: ");
		int quantidade=sc.nextInt();
		System.out.println("digite o valor do produto: ");
		double valor=sc.nextDouble();
		sc.nextLine();
		double valorTotal=valor*quantidade;
		System.out.println("total R$: "+valorTotal);
		return valorTotal;
	}
	
	public static void exibirProdutos(String nomes,double valorTotal) {
		System.out.println("nome: "+nomes);
		System.out.println("total R$: "+valorTotal);
	}
	
	public static void listarProdutos(String[]nomes,int valorTotal) {
		System.out.println("====produtos cadastrados=======");
		for(int i=0;i<valorTotal;i++) {
			System.out.println(i+ " - "+nomes[i]);
		}
	}
    

    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	String nomes[]=new String[10];
    	double totais[]=new double[10];
    	int opc;
    	int index=0;
      

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Calcular total");
            System.out.println("3 - Exibir dados do produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            
            opc=sc.nextInt();
            sc.nextLine();
            
            
            if(opc==0) {
            	break;
            }
            
            switch (opc) {
			case 1:
				if(index<nomes.length) {
					cadastrar(nomes, index, sc);
					totais[index]=0;
					index++;
				}else {
					System.out.println("carrinho cheio!!");
				}
				break;

			case 2:
				if(index==0) {
					System.out.println("nenhum produto cadastradao!");
				}else {
					listarProdutos(nomes, index);
					System.out.println("escolha o produto pelo index: ");
					int i=sc.nextInt();
					sc.nextLine();
					if(i>=0 && i<index) {
						totais[i]=valorTotal(sc);
						
					}else {
						System.out.println("indice incorreto!!");
					}
				}
				break;
			case 3:
				if(index==0) {
					System.out.println("nenhum produto encontrado!!");
				}else {
					listarProdutos(nomes, index);
					int j=sc.nextInt();
					if(j>=0 && j<index) {
						exibirProdutos(nomes[j], totais[j]);
					}else {
						System.out.println("indice incorreto!!");
					}
				}
				
			}
         

            
            

        } while (true);

    
    }
}