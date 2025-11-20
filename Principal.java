import java.util.*;
public class Principal{
    public static void main(String[] args) {
        PalindromosSimples chamar = new PalindromosSimples();
        Scanner leitor = new Scanner(System.in);
        int op = 0;

        while (op != 5) {
            System.out.println("\n---- MENU PALÍNDROMOS ----");
            System.out.println("1 - Palavra");
            System.out.println("2 - Frase");
            System.out.println("3 - Sequência numérica");
            System.out.println("4 - Data");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            op = Integer.parseInt(leitor.nextLine());

            switch (op) {
                case 1:
                    System.out.print("Digite a palavra: ");
                    String entrada = leitor.nextLine();

                    boolean resultado = chamar.ePalindromo(chamar.eliminarTexto(entrada));

                    if (resultado) {
                    System.out.println("É palíndromo!");
                    } 
                    else {
                        System.out.println("Não é palíndromo.");
                    }
                break;

                case 2:
                    System.out.print("Digite a frase: ");
                    System.out.println(chamar.ePalindromo(chamar.eliminarTexto(leitor.nextLine())));
                    String enter = leitor.nextLine();

                    boolean result = chamar.ePalindromo(chamar.eliminarTexto(enter));

                    if (result) {
                    System.out.println("É palíndromo!");
                    } 
                    else {
                        System.out.println("Não é palíndromo.");
                    }

                case 3:
                    System.out.print("Digite a sequência numérica: ");
                    System.out.println(chamar.ePalindromo(chamar.eliminarNumeros(leitor.nextLine())));
                    String entr = leitor.nextLine();

                    boolean result2 = chamar.ePalindromo(chamar.eliminarTexto(entr));

                    if (result2) {
                    System.out.println("É palíndromo!");
                    } 
                    else {
                        System.out.println("Não é palíndromo.");
                    }
                break;

                case 4:
                    System.out.print("Digite a data: ");
                    System.out.println(chamar.palindromoDado(leitor.nextLine()));
                    String enter3 = leitor.nextLine();

                    boolean result3 = chamar.ePalindromo(chamar.eliminarTexto(enter3));

                    if (result3) {
                        System.out.println("A data é palíndromo!");
                    } 
                    else {
                        System.out.println("A data não é palíndromo.");
                    }
                break;

                case 5:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        leitor.close();
    }
}
