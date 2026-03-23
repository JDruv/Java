import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        /* Gestione voti studenti

           Input: voti di N studenti in un array

           Output: media, massimo, minimo, numero di promossi (≥ 6)

           Extra: Menu dove chiedi la stampa dei : 
              studenti con voto più alto (>8),
              studenti con voto più basso (<6),
              tutti gli studenti con i lori voti
        */


        // la mia idea è di creare una classe di oggetti "Registro" che contiene nome e voto, e poi fare le operazioni richieste su questo ogetto.
       
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci il numero di studenti: ");

        int numeroStudenti = scanner.nextInt();
        scanner.nextLine(); // consuma il newline rimasto dopo nextInt()

        // per test
        System.out.println("Numero di studenti: " + numeroStudenti);

        Registro[] registroStudenti = new Registro[numeroStudenti];
        registroStudenti = inserisciStudenti(registroStudenti, scanner);

        //per test
      //  stampaRegistro(registroStudenti);

        mediaRegistro(registroStudenti); // calcola e stampa la media dei voti
        stampaVotiAlti(registroStudenti); // stampa gli studenti con voti alti (>8)
        stampaVotiBassi(registroStudenti); // stampa gli studenti con voti bassi (<6)
        stampaRegistro(registroStudenti); // stampa tutti gli studenti con i loro voti

        scanner.close();
    }

    public static class Registro {
        String nome;
        String cognome;
        int voto;

        public Registro(String nome, String cognome, int voto){
            this.nome = nome;
            this.cognome = cognome;
            this.voto = voto;
        }

        public String getNome() {
            return nome;
        }

        public String getCognome() {
            return cognome;
        }

        public int getVoto() {
            return voto;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public void setCognome(String cognome) {
            this.cognome = cognome;
        }

        public void setVoto(int voto) {
            this.voto = voto;
        }

    }

    public static Registro[] inserisciStudenti(Registro[] registroStudenti, Scanner scanner){

        // riempiamo il registro
        String nome;
        String cognome;
        int voto;
        // per test
        // System.out.println("Lunghezza del registro: " + registroStudenti.length);
        System.out.println("Inserisci i dati degli studenti");
        for (int i=0; i<registroStudenti.length; i++){
            System.out.println("Dati Studente " + (i+1) + ":");
            System.out.println("Nome : ");
            nome = scanner.nextLine();
            System.out.println("Cognome : ");
            cognome = scanner.nextLine();
            System.out.println("Voto : ");
            voto = scanner.nextInt();
            scanner.nextLine(); 

            registroStudenti[i] = new Registro(nome, cognome, voto);
        }
        return registroStudenti;
    }

    public static void stampaRegistro(Registro[] registroStudenti){
        System.out.println("\n****Registro studenti**** \n");
        for (int i=0; i<registroStudenti.length; i++){
            System.out.println ("Studente " + (i+1) + " : " + registroStudenti[i].getNome() + " " + registroStudenti[i].getCognome() + " - Voto: " + registroStudenti[i].getVoto());
        }
    }

    public static void mediaRegistro(Registro[] registroStudenti){

        int sommaVoti = 0;
        for(int i=0; i< registroStudenti.length; i++){
            sommaVoti += registroStudenti[i].getVoto();
        }
        double media = (double) sommaVoti / registroStudenti.length;
        System.out.println("La media dei voti è: " + media);
    }

    public static void stampaVotiAlti(Registro[] registroStudenti){
        int count = 0;
        System.out.println("\nStudenti con voti alti : \n");
        for (int i=0; i<registroStudenti.length; i++){
            if(registroStudenti[i].getVoto() > 8){
                System.out.println("Studenti " + (i+1) + " : " + registroStudenti[i].getNome() + " " + registroStudenti[i].getCognome() + " - Voto : " + registroStudenti[i].getVoto());
                count++;
            }
        }
        System.out.println("Numero di studenti con voti alti : " + count);
    }

    public static void stampaVotiBassi(Registro[] registroStudenti){
        int count = 0;
        System.out.println("\nStudenti con voti bassi : \n");
        for (int i=0; i<registroStudenti.length; i++){
            if(registroStudenti[i].getVoto() < 6){
                System.out.println("Studenti " + (i+1) + " : " + registroStudenti[i].getNome() + " " + registroStudenti[i].getCognome() + " - Voto : " + registroStudenti[i].getVoto());
                count++;
            }
        }
        System.out.println("Numero di studenti con voti bassi : " + count);
    }



}
