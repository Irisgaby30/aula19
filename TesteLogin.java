import java.util.Scanner;

public class TesteLogin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaLogin sistema = new SistemaLogin();
        System.out.println("Digite o login:");
        String login = scanner.nextLine();
        System.out.println("Digite a senha:");
        String senha = scanner.nextLine();
        try {
            sistema.fazerLogin(login, senha);
        } catch (LoginInvalidoException e) {
            System.out.println("Acesso Negado:Credenciais Incorretas ");
        } finally {
            scanner.close();
        }
        
    }
    
}
