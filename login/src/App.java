import java.util.Scanner;
import service.Login;

public class App {
    public static void main(String[] args) {
        Login sistema = new Login();
        Scanner in = new Scanner(System.in);

        String email = "druv@gmail.com";
        String password = "druv123";
        
        boolean continua = true; 

        while (continua) {
            System.out.println("\n--- MENU PRINCIPALE ---");
            System.out.println("1. Registrazione");
            System.out.println("2. Login");
            System.out.println("3. Login Admin");
            System.out.println("4. Esci");
            System.out.print("Scelta: ");

            if (!in.hasNextInt()) {
                System.out.println("Inserisci un numero valido!");
                in.nextLine();
                continue;
            }

            int scelta = in.nextInt();
            in.nextLine(); 

            if (scelta == 1) {
                sistema.registrazione();
            } else if (scelta == 2) {
                sistema.login();
            } else if (scelta == 3) {
                sistema.loginRapido(email, password);
            } else if (scelta == 4) {
                System.out.println("Arrivederci!");
                continua = false; 
            } else {
                System.out.println("Opzione non valida.");
            }
        }
    }
}