package service;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import user.Persona;
import com.google.gson.Gson;

import java.io.FileReader;

public class Login {

    Scanner scanner = new Scanner(System.in);
    SalvaUtente hashSalvaUtente = new SalvaUtente();

    public void login() {
        System.out.println("Sezione login");
        System.out.println("inserisci la tua email : ");
        String email = scanner.nextLine();
        System.out.println("inserisci la tua password : ");
        String passwordUtente = scanner.nextLine();

        File fileUtente = new File("users/" + email + ".json");

        if (!fileUtente.exists()) {
            System.out.println("Utente non trovato");
            return;
        }

        Persona utente = null;
        try (FileReader reader = new FileReader(fileUtente)) {
            Gson gson = new Gson();
            utente = gson.fromJson(reader, Persona.class);
        } catch (IOException e) {
            System.out.println("Errore durante il login: " + e.getMessage());
            return;
        }

        if (utente != null) {
            String hashInserito = hashSalvaUtente.hashPassword(passwordUtente);
            if (utente.getPassword().equals(hashInserito)) {
                System.out.println("Login effettuato con successo!");
                System.out.println("Benvenuto " + utente.getNome() + " " + utente.getCognome());
                Home homeUtente = new Home(utente);
                homeUtente.menuHome();
            } else {
                System.out.println("Password errata");
            }
        }
    }

    public void loginRapido(String email, String password) {
        File fileUtente = new File("users/" + email + ".json");

        if (!fileUtente.exists()) {
            System.out.println("Utente non trovato");
            return;
        }

        Persona utente = null;
        try (FileReader reader = new FileReader(fileUtente)) {
            Gson gson = new Gson();
            utente = gson.fromJson(reader, Persona.class);
        } catch (IOException e) {
            System.out.println("Errore durante il login: " + e.getMessage());
            return;
        }

        if (utente != null) {
            String hashInserito = hashSalvaUtente.hashPassword(password);
            if (utente.getPassword().equals(hashInserito)) {
                System.out.println("Login effettuato con successo!");
                System.out.println("Benvenuto " + utente.getNome() + " " + utente.getCognome());
                Home homeUtente = new Home(utente);
                homeUtente.menuHome();
            } else {
                System.out.println("Password errata");
            }
        }
    }

    public void registrazione() {
        System.out.println("Benvenuto, inserisci i tuoi dati per registrarti");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Cognome: ");
        String cognome = scanner.nextLine();
        System.out.print("Numero: ");
        int numero = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (!nome.isEmpty() && !cognome.isEmpty() && !email.isEmpty() && !password.isEmpty()) {
            String passwordHash = hashSalvaUtente.hashPassword(password);
            Persona nuovoUtente = new Persona(nome, cognome, email, numero, passwordHash);
            SalvaUtente salvaUtente = new SalvaUtente();
            salvaUtente.salvaUtente(nuovoUtente);
            System.out.println("Registrazione completata!");
            System.out.println("Ora puoi efettuare il login");
            login();

        } else {
            System.out.println("Errore, campi mancanti. Riprova.");
            return;
        }
    }
}