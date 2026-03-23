package service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import user.Persona;

public class SalvaUtente {

    public void salvaUtente(Persona utente) {
        File cartellaUsers = new File("users");

        if (!cartellaUsers.exists()) {
            boolean creata = cartellaUsers.mkdir();
            if (creata) {
                System.out.println("Cartella 'users' creata con successo.");
            }
        }

        File fileUtente = new File("users/" + utente.getEmail() + ".json");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String jsonDati = gson.toJson(utente);

        try (FileWriter writer = new FileWriter(fileUtente)) {
            writer.write(jsonDati);
            System.out.println("Utente salvato correttamente: " + fileUtente.getName());
        } catch (IOException e) {
            System.out.println("Errore durante il salvataggio: " + e.getMessage());
        }
    }

    public String hashPassword(String password) {
        String passwordHash = Integer.toString(password.hashCode());
        System.out.println("La tua password hashata è: " + passwordHash);
        return passwordHash;
    }

}
