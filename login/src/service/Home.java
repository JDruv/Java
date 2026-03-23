package service;

import java.io.File;
import java.util.Scanner;
import user.Persona;

public class Home {

    public enum CampoUtente {
        NOME,
        COGNOME,
        EMAIL,
        NUMERO,
        PASSWORD
    }

    private Persona UtenteLoggato;
    boolean inHome = true;
    Scanner scanner = new Scanner(System.in);

    public Home(Persona UtenteLoggato) {
        this.UtenteLoggato = UtenteLoggato;
    }

    public void menuHome() {
        System.out.println("Benvenuto nella home " + UtenteLoggato.getNome() + " " + UtenteLoggato.getCognome());

        while (inHome) {
            System.out.println("0. Esci");
            System.out.println("1. logout");
            System.out.println("2. Visualizza tutti i dati");
            System.out.println("3. Modifica dati");
            System.out.println("4. Elimina account");

            int scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {

                case 1:
                    inHome = false;
                    break;

                case 2:
                    mostraProfilo();
                    break;

                case 3:
                    modificaDati();
                    break;

                case 4:
                    eliminaUtente(false);
                    break;

                case 0:
                    inHome = false;
                    System.exit(0);
                    break;

                default:
                    System.out.println("Inserisici un'opzione valido");
                    break;
            }

        }

    }

    private void mostraProfilo() {

        System.out.println("Tutti i tuoi dati : \n" + UtenteLoggato.toString());
    }

    private void modificaDati() {

        boolean bool = true;
        while (bool) {
            System.out.println("0. Esci");
            System.out.println("quale campo vuoi modificare? \n 1. nome\n 2. cognome\n 3. email\n 4. numero\n 5. password");

            int scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {

                case 1:
                    System.out.println("Inserisci un nuovo nome");
                    String nuovoNome = scanner.nextLine();
                    nuovoDato(CampoUtente.NOME, nuovoNome);
                    break;

                case 2:
                    System.out.println("Inserisci un nuovo cognome");
                    String nuovoCognome = scanner.nextLine();
                    nuovoDato(CampoUtente.COGNOME, nuovoCognome);
                    break;

                case 3:
                    System.out.println("Inserisci una nuova email");
                    String nuovoEmail = scanner.nextLine();
                    nuovoDato(CampoUtente.EMAIL, nuovoEmail);
                    break;

                case 4:
                    System.out.println("Inserisci nuov numero");
                    String nuovoNumero = scanner.nextLine();
                    nuovoDato(CampoUtente.NUMERO, nuovoNumero);
                    break;

                case 5:
                    System.out.println("Inserisci vecchia password");
                    String vecchiaPassword = scanner.nextLine();
                    System.out.println("Inserisci nuova password");
                    String nuovaPassword = scanner.nextLine();
                    nuovoDato(CampoUtente.PASSWORD, vecchiaPassword, nuovaPassword);
                    break;

                case 0:
                    bool = false;
                    break;

                default:
                    System.out.println("Inserisici un'opzione valido");
                    break;
            }

        }

    }

    private void eliminaUtente(boolean salta) {

        if(!salta){
        System.out.println("Sei sicuro di voler eliminare il tuo account? 1.[si] 2.[no]");

        if (!scanner.hasNextInt()) {
            System.out.println("Inserimento non valido.");
            scanner.nextLine();
            return;
        }

        int scelta = scanner.nextInt();
        scanner.nextLine();

        if (scelta == 1) {
            File fileUtente = new File("users/" + UtenteLoggato.getEmail() + ".json");

            if (fileUtente.exists()) {
                if (fileUtente.delete()) {
                    System.out.println("Account eliminato con successo.");
                    this.UtenteLoggato = null;
                    this.inHome = false;
                } else {
                    System.out.println("Errore: Impossibile eliminare il file. Assicurati che non sia aperto altrove.");
                }
            } else {
                System.out.println("Errore: File utente non trovato.");
            }
        } else if (scelta == 2) {
            System.out.println("Eliminazione annullata.");
        } else {
            System.out.println("Opzione non valida.");

        }

    }else {
        File fileUtente = new File("users/" + UtenteLoggato.getEmail() + ".json");
          fileUtente.delete();
    }

}

    private void nuovoDato(CampoUtente campo, String nuovoDato) {

        switch (campo) {

            case NOME:
                UtenteLoggato.setNome(nuovoDato);
                System.out.println("Nome modificato con successo.");
                break;

            case COGNOME:
                UtenteLoggato.setCognome(nuovoDato);
                System.out.println("Cognome modificato con successo.");
                break;

            case EMAIL:
                eliminaUtente(true);
                UtenteLoggato.setEmail(nuovoDato);
                System.out.println("Email modificata con successo.");

                break;

            case NUMERO:
                int numero = Integer.parseInt(nuovoDato);
                UtenteLoggato.setNumero(numero);
                System.out.println("Numero modificato con successo.");
                break;

            default:
                System.out.println("Campo non valido.");
        }

        SalvaUtente salvaUtente = new SalvaUtente();
        salvaUtente.salvaUtente(UtenteLoggato);
    }

    public void nuovoDato(CampoUtente campo, String vecchiaPassword, String nuovaPassword) {
        SalvaUtente HashPass = new SalvaUtente();
        if (!vecchiaPassword.isEmpty() && !nuovaPassword.isEmpty()) {
            if (campo == CampoUtente.PASSWORD) {
                String passwordAttuale = UtenteLoggato.getPassword();
                String vecchiaPasswordHash = HashPass.hashPassword(vecchiaPassword);
                if (passwordAttuale.equals(vecchiaPasswordHash)) {
                    String nuovaPasswordHash = HashPass.hashPassword(nuovaPassword);
                    UtenteLoggato.setPasswordHash(nuovaPasswordHash);
                    SalvaUtente salvaUtente = new SalvaUtente();
                    salvaUtente.salvaUtente(UtenteLoggato);
                }

            }
        }

    }

}
