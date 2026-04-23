// Sistema de Alunos e Média
// Desenvolva um programa em Java que utilize métodos e um menu de opções para calcular a média dos alunos (array)

// O programa deve apresentar o seguinte menu:
// 1 - Cadastrar aluno (nome, nota1 e nota2)
// 2 - Calcular média (média das duas notas)
// 3 - Exibir dados
// 0 – Sair

// OBS: Armazenar informações usando ARRAY
import java.util.Scanner;
public class ex1 {

    public static void cadastrarAluno(String[] nome, double[] nota1, double[] nota2, int index, Scanner scanner){
        System.out.println("Digite seu nome: ");
        nome[index] = scanner.nextLine();
        System.out.println("Digite sua primeira nota: ");
        nota1[index] = scanner.nextDouble();
        System.out.println("Digite sua segunda nota: ");
        nota2[index] = scanner.nextDouble();
    }

    public static double calcularMedia(double n1, double n2){
        return (n1 + n2) / 2;
    }

    public static void listarAlunos(String[] nome, int total){
        System.out.println("Alunos cadastrados");
        for(int i = 0; i < total; i++){
            System.out.println(i + " - " + nome[i]);
        }
    }

    public static void exibirDados(String nome, double n1, double n2, double media){
        System.out.println("Nome: " + nome);
        System.out.println("Nota 1: " + n1);
        System.out.println("Nota 2: " + n2);
        System.out.println("Media: " + media);
    }

    public static void main(String[] args){
        int index = 0;
        String[] nome = new  String[10];
        double[] nota1 = new double[10];
        double[] nota2 = new double[10];
        Scanner scanner = new Scanner(System.in);

        for(;;){
            System.out.println("Menu de opções");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Calcular media");
            System.out.println("3 - Exibir dados");
            System.out.println("4 - Sair");
            
            System.out.println("Digite uma opção: ");
            int opc = scanner.nextInt();
            scanner.nextLine();

            if(opc == 4){
                System.out.println("Saindo...");
                break;
            }

            switch (opc){
                case 1:
                    cadastrarAluno(nome, nota1, nota2, index, scanner);
                    index++;
                    break;
                case 2:
                    if(index == 0){
                        System.out.println("Nenhum aluno cadastrado");
                    } else{
                        listarAlunos(nome, index);
                        System.out.println("Escolha um indice: ");
                        int indice = scanner.nextInt();

                        if(indice >= 0 && indice < index){
                            double media = calcularMedia(nota1[indice], nota2[indice]);
                            System.out.println("Media: " + media);
                        } else{
                            System.out.println("Indice errado");
                        }
                    }
                    break;
                case 3:
                    if(index == 0){
                        System.out.println("Nenhum aluno cadastrado");
                    } else{
                        listarAlunos(nome, index);
                        System.out.println("Escolha um indice: ");
                        int indice2 = scanner.nextInt();
                        
                        if(indice2 >=0 && indice2 < index){
                            double media = calcularMedia(nota1[indice2], nota2[indice2]);
                            exibirDados(nome[indice2], nota1[indice2], nota2[indice2], media);
                        } else{
                            System.out.println("Opcao invalida");
                        }
                    }
                    break;
                    
            }
        }
    }
}
