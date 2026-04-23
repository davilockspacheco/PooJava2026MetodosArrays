import java.util.Scanner;

public class Vendedor {
	public static void cadastrar(String[] nomes,double[] totais, int index, Scanner sc) {
		System.out.print("informe seu nome: ");
		nomes[index]=sc.nextLine();
		System.out.print("informe seu total de vendas: ");
		totais[index]=sc.nextDouble();
		sc.nextLine();
	}
	public static double comissao(double totais){
		return totais*0.10;
	}
	public static void listarVendedores(String[]nomes, int total) {
		System.out.println("========vendedores cadastrados==========");
		for(int i=0;i<total;i++) {
			System.out.println(i+ " - "+ nomes[i]);
		}
	}
	public static void exibir(String nomes,double comissao) {
		System.out.println("nome: "+nomes);
		System.out.println("comissao: "+comissao);
	}
	
	public static void main(String[] args) { 
		Scanner sc=new Scanner(System.in);
		String nomes[]=new String[10];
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
			
			if(opc==0) {
				break;
			}
			
			switch (opc) {
			case 1:
				cadastrar(nomes, comissoes, index, sc);
				index++;
				break;

			case 2:
				if(index==0) {
					System.out.println("index inválido!");
				}else {
					listarVendedores(nomes, index);
					System.out.println("informe o index desejado: ");
					int i=sc.nextInt();
					if(i>=0 && i<index) {
					 double v=comissao(comissoes[i]);
					 System.out.println("o valor da comissão é: "+ v);
					}
				}
				break;
			case 3:
				listarVendedores(nomes, index);
				System.out.println("informe a opção desejada: ");
				int j=sc.nextInt();
				if(j>=0 && j<index) {
					exibir(nomes[j], comissao(comissoes[j]));
				}
				
			}
			
			
		} while (true);
		System.out.println("fim do Programa!!");
	}
	

}
