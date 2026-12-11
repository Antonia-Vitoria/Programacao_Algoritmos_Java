import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        ArrayList<String> despesa = new ArrayList<>();

        int escolha;
        double compraDespesa, totalDespesa;
        totalDespesa = 0;
        compraDespesa = 0;

        System.out.println("- - - - - - - - - - BEM - VINDO A DESPESAS - - - - - - - - - -");

        do {
            System.out.println("""
                    \nEscolha a opção desejada:
                    1 - Cadastrar despesa
                    2 - Listar despesas
                    3 - Alterar despesa
                    4 - Excluir despesa
                    5 - Consultar quantidade de despesas
                    6 - Consultar valor das despesas
                    7 - Encerrar o programa
                    """);
            escolha = input.nextInt();
            input.nextLine();
            
            switch (escolha) {
                case 1:
                    System.out.println("Você escolheu a opção 1\nDigite uma despesa:");
                    String adicionar = input.nextLine();
                    despesa.add(adicionar);
                    
                    System.out.println("Digite o valor R$: ");
                    compraDespesa = input.nextDouble();

                    totalDespesa += compraDespesa;
                    System.out.println("");

                    System.out.printf("Sua despesa ate o momento é de: %.2f\n", totalDespesa);

                    System.out.println("");

                    break;
                case 2:
                    if (despesa.isEmpty() == true) {
                        System.out.println("Sua lista esta vazia");
                    } else {
                        for (int i = 0; i < despesa.size(); i++) {
                            System.out.printf("%d° - %s\n", i + 1, despesa.get(i));
                        }
                    }
                    System.out.println("");
                    break;

                case 3:
                    System.out.println("Escolha o numero para alterar:");
                    for (int i = 0; i < despesa.size(); i++) {
                        System.out.printf("%d° - %s\n", i + 1, despesa.get(i));
                    }
                    int alterar = input.nextInt();
                    input.nextLine();

                    System.out.println("Digite o novo título:");
                    String titulo = input.nextLine();

                    despesa.set(alterar - 1, titulo);
                    System.out.println("Despesa alterada!\n");

                    break;

                case 4:
                    System.out.println("Qual despesa você deseja excluir?\n");
                    System.out.println("Lista atual: " + despesa);

                    System.out.print("Digite o nome que deseja excluir: ");
                    String nomeRemover = input.nextLine();

                    despesa.remove(nomeRemover);

                    break;

                case 5:
                    if (despesa.isEmpty() == true) {
                        System.out.println("Sua lista esta vazia");
                    }
                    System.out.println("Quantidade de despesas cadastradas: " + despesa.size());
                    break;

                case 6:
                    System.out.printf("O valor total das despesas ate o momento é de\nR$: %.2f\n", totalDespesa);
                    break;

                case 7:
                    System.out.println("Programa encerrado.\n");
                    break;
                default:
                    System.out.println("ERROR!\nOpção errada! Tente novamente");
                    break;
            }
        } while (escolha != 7);

        input.close();
    }
}
