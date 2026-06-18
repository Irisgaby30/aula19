
import java.util.InputMismatchException;
import java.util.Scanner;


public class DivisaoSegura {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        boolean sucesso = false;
        while(!sucesso) {
            try {
                System.out.println("Digite o primeiro número inteiro:");
                int num1 = scanner.nextInt();
                System.out.println("Digite o segundo número inteiro:");
                int num2 = scanner.nextInt();
                int resultado = num1 /num2;
                System.out.println("Resultado:" + resultado);
                    sucesso = true;
            } catch (InputMismatchException e) {
                System.out.println("Erro: você deve didgitar apenas números inteiros.");           
            scanner.nextInt();
            } catch (ArithmeticException e) {
                System.out.println("Erro: não é possivel dividir por zero.");
            } catch (Exception e) {
            System.out.println("Ocorreu um erro inespeerado.");
            }
            if(!sucesso){
                System.out.println("Por favor ,tente novamente.\n");
            }
        }
        scanner.close();
    }
}
