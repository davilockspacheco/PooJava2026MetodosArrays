// Sistema de Produtos e Desconto
// Desenvolva um programa em Java que utilize métodos e um menu de opções para calcular o preço final de produtos (array)

// O programa deve apresentar o seguinte menu:
// 1 - Cadastrar produto (nome e preço)
// 2 - Calcular desconto (10% sobre o preço)
// 3 - Exibir dados
// 0 – Sair

// OBS: Armazenar informações usando ARRAY
import java.util.Scanner;
public class ex2 {

    public static void cadastrarProduto(String[] nome, double[] preco, int index, Scanner scanner){
        System.out.println("Digite o nome do produto: ");
        nome[index] = scanner.nextLine();

        System.out.println("Digite o preço: ");
        preco[index] = scanner.nextDouble();
        scanner.nextLine();
    }

    public static double calcularDesconto(double valor){
        return valor - (valor * 0.10);
    }

    public static void listarProdutos(String[] nome,int total){
        System.out.println("Produtos Cadastrados");
        for(int i = 0; i < total; i++){
            System.out.println(i + " - " + nome[i]);
        }
    }

    public static void exibirDados(String nome, double preco, double valorFinal){
        System.out.println("Nome do produto: " + nome);
        System.out.println("Preço original: " + preco);
        System.out.println("Preço com desconto: " + valorFinal);
    }

    public static void main(String[] args){
        int index = 0;

        String[] nome = new String[10];
        double[] preco = new double[10];

        Scanner scanner = new Scanner(System.in);

        for(;;){
            System.out.println("\nMenu de opções");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Calcular desconto");
            System.out.println("3 - Exibir dados");
            System.out.println("0 - Sair");

            System.out.println("Escolha uma opção: ");
            int opc = scanner.nextInt();
            scanner.nextLine();

            if(opc == 0){
                System.out.println("Saindo...");
                break;
            }

            switch (opc){
                case 1:
                    cadastrarProduto(nome, preco, index, scanner);
                    index++;
                    break;

                case 2: 
                    if(index == 0){
                        System.out.println("Nenhum produto cadastrado!");
                    } else{
                        listarProdutos(nome, index);
                        System.out.println("Escolha um indice: ");
                        int indice = scanner.nextInt();

                        if(indice >= 0 && indice < index){
                            double valor = calcularDesconto(preco[indice]);
                            System.out.println("Preço com desconto: " + valor);
                        } else{
                            System.out.println("Indice errado");
                        }
                    }
                    break;

                case 3:
                    if(index == 0){
                        System.out.println("Nenhum produto encontrado");
                    } else{
                        listarProdutos(nome, index);
                        System.out.println("Escolha um indice: ");
                        int indice = scanner.nextInt();

                        if(indice >= 0 && indice < index){
                            double valor = calcularDesconto(preco[indice]);
                            exibirDados(nome[indice], preco[indice], valor);
                        } else{
                            System.out.println("Indice incorreto");
                        }
                    }
                    break;
            }
        }
    }
}
