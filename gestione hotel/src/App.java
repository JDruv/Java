import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.regex.Pattern;

/**
 * ============================================================================
 * SISTEMA DI GESTIONE HOTEL ENTERPRISE LEVEL
 * ============================================================================
 * Questo file contiene l'intero ecosistema del gestionale.
 * In un progetto reale, ogni classe e interfaccia sarebbe in un file separato.
 */
public class App {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GestoreHotel gestore = new GestoreHotel("Grand Hotel Paradiso", "Viale dell'Oceano 1, Roma", 5);

    public static void main(String[] args) {
        inizializzaDatiDiProva();
        boolean inEsecuzione = true;

        System.out.println("=========================================");
        System.out.println(" Benvenuto nel Sistema Gestionale " + gestore.getNomeHotel());
        System.out.println("=========================================");

        while (inEsecuzione) {
            mostraMenu();
            int scelta = leggiIntero("Scegli un'opzione: ");

            try {
                switch (scelta) {
                    case 1 -> gestore.mostraStatoStanze();
                    case 2 -> registraNuovoCliente();
                    case 3 -> gestore.mostraClienti();
                    case 4 -> gestisciPrenotazione();
                    case 5 -> gestisciCheckIn();
                    case 6 -> gestisciCheckOut();
                    case 7 -> gestisciServiziExtra();
                    case 8 -> gestisciManutenzionePulizia();
                    case 9 -> visualizzaBilancio();
                    case 0 -> {
                        System.out.println("Chiusura del sistema in corso... Arrivederci!");
                        inEsecuzione = false;
                    }
                    default -> System.out.println("Errore: Opzione non valida.");
                }
            } catch (Exception e) {
                System.out.println("ERRORE DI SISTEMA: " + e.getMessage());
            }
            System.out.println("\nPremi INVIO per continuare...");
            scanner.nextLine();
        }
    }

    // --- METODI DI INTERFACCIA UTENTE (UI) ---

    private static void mostraMenu() {
        System.out.println("\n--- MENU PRINCIPALE ---");
        System.out.println("1. Visualizza stato di tutte le stanze");
        System.out.println("2. Registra nuovo cliente");
        System.out.println("3. Visualizza anagrafica clienti");
        System.out.println("4. Crea Nuova Prenotazione");
        System.out.println("5. Effettua Check-In");
        System.out.println("6. Effettua Check-Out ed emetti Fattura");
        System.out.println("7. Aggiungi Servizio Extra (Ristorante, SPA...)");
        System.out.println("8. Gestione Pulizie e Manutenzione");
        System.out.println("9. Visualizza Bilancio Hotel");
        System.out.println("0. Esci dal programma");
    }

    private static void registraNuovoCliente() {
        System.out.println("\n--- REGISTRAZIONE CLIENTE ---");
        String nome = leggiStringa("Nome: ");
        String cognome = leggiStringa("Cognome: ");
        String cf;
        do {
            cf = leggiStringa("Codice Fiscale (16 caratteri): ").toUpperCase();
        } while (!Validatore.validaCodiceFiscale(cf));

        String email;
        do {
            email = leggiStringa("Email: ");
        } while (!Validatore.validaEmail(email));

        String telefono = leggiStringa("Telefono: ");

        Cliente nuovoCliente = new Cliente(nome, cognome, cf, email, telefono);
        gestore.aggiungiCliente(nuovoCliente);
        System.out.println("SUCCESS: Cliente " + nome + " " + cognome + " registrato correttamente.");
    }

    private static void gestisciPrenotazione() {
        System.out.println("\n--- NUOVA PRENOTAZIONE ---");
        String cf = leggiStringa("Inserisci CF Cliente: ");
        Cliente c = gestore.trovaCliente(cf);
        if (c == null) {
            System.out.println("Cliente non trovato! Registralo prima.");
            return;
        }

        LocalDate dataInizio = leggiData("Data Arrivo (GG/MM/AAAA): ");
        LocalDate dataFine = leggiData("Data Partenza (GG/MM/AAAA): ");

        if (dataInizio.isAfter(dataFine) || dataInizio.isBefore(LocalDate.now())) {
            System.out.println("ERRORE: Date non valide.");
            return;
        }

        TipoStanza tipo = scegliTipoStanza();
        Stanza stanzaDisponibile = gestore.trovaStanzaDisponibile(tipo, dataInizio, dataFine);

        if (stanzaDisponibile != null) {
            Prenotazione p = new Prenotazione(c, stanzaDisponibile, dataInizio, dataFine);
            gestore.aggiungiPrenotazione(p);
            System.out.println("SUCCESS: Prenotazione effettuata! ID: " + p.getId());
        } else {
            System.out.println("Spiacenti, nessuna stanza " + tipo + " disponibile in quelle date.");
        }
    }

    private static void gestisciCheckIn() {
        String idPrenotazione = leggiStringa("Inserisci ID Prenotazione per il Check-In: ");
        gestore.effettuaCheckIn(idPrenotazione);
    }

    private static void gestisciCheckOut() {
        String numeroStanza = leggiStringa("Inserisci numero Stanza per il Check-Out: ");
        gestore.effettuaCheckOut(numeroStanza);
    }

    private static void gestisciServiziExtra() {
        String numStanza = leggiStringa("Inserisci numero Stanza: ");
        Prenotazione p = gestore.trovaPrenotazioneAttivaPerStanza(numStanza);
        if (p == null) {
            System.out.println("Nessun cliente attivo in questa stanza.");
            return;
        }

        System.out.println("Servizi: 1. SPA (50€)  2. Ristorante (35€)  3. Minibar (15€)");
        int s = leggiIntero("Scelta: ");
        switch (s) {
            case 1 -> p.aggiungiServizio(new ServizioExtra("Accesso SPA", 50.0));
            case 2 -> p.aggiungiServizio(new ServizioExtra("Cena Ristorante", 35.0));
            case 3 -> p.aggiungiServizio(new ServizioExtra("Consumazione Minibar", 15.0));
            default -> System.out.println("Servizio non valido.");
        }
        System.out.println("Servizio addebitato alla stanza " + numStanza);
    }

    private static void gestisciManutenzionePulizia() {
        String numStanza = leggiStringa("Inserisci numero Stanza: ");
        System.out.println("1. Imposta in Pulizia  2. Imposta Libera  3. Imposta in Manutenzione");
        int s = leggiIntero("Scelta: ");
        gestore.cambiaStatoStanza(numStanza, s);
    }

    private static void visualizzaBilancio() {
        System.out.println("\n--- BILANCIO HOTEL ---");
        System.out.println("Fatturato Totale: €" + gestore.getFatturatoTotale());
    }

    // --- UTILITIES DI INPUT ---

    private static String leggiStringa(String messaggio) {
        System.out.print(messaggio);
        return scanner.nextLine().trim();
    }

    private static int leggiIntero(String messaggio) {
        while (true) {
            System.out.print(messaggio);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Errore: Devi inserire un numero intero.");
            }
        }
    }

    private static LocalDate leggiData(String messaggio) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            System.out.print(messaggio);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Errore: Formato data errato. Usa GG/MM/AAAA.");
            }
        }
    }

    private static TipoStanza scegliTipoStanza() {
        System.out.println("Seleziona Tipo Stanza: 1. SINGOLA  2. DOPPIA  3. SUITE");
        int s = leggiIntero("Scelta: ");
        return switch (s) {
            case 1 -> TipoStanza.SINGOLA;
            case 2 -> TipoStanza.DOPPIA;
            case 3 -> TipoStanza.SUITE;
            default -> TipoStanza.DOPPIA;
        };
    }

    private static void inizializzaDatiDiProva() {
        gestore.aggiungiStanza(new Stanza("101", 1, TipoStanza.SINGOLA, 60.0));
        gestore.aggiungiStanza(new Stanza("102", 1, TipoStanza.DOPPIA, 90.0));
        gestore.aggiungiStanza(new Stanza("103", 1, TipoStanza.DOPPIA, 90.0));
        gestore.aggiungiStanza(new Stanza("201", 2, TipoStanza.SUITE, 250.0));

        gestore.aggiungiCliente(new Cliente("Mario", "Rossi", "RSSMRA80A01H501A", "mario@email.com", "3331234567"));
        gestore.aggiungiCliente(new Cliente("Giulia", "Bianchi", "BNCGLI90B41H501B", "giulia@email.com", "3339876543"));
    }
}

/**
 * ============================================================================
 * CLASSI DI BUSINESS LOGIC E DATI
 * ============================================================================
 */

// 1. ENUMERAZIONI
enum StatoStanza {
    LIBERA, OCCUPATA, IN_PULIZIA, IN_MANUTENZIONE
}

enum TipoStanza {
    SINGOLA, DOPPIA, TRIPLA, SUITE
}

enum StatoPrenotazione {
    ATTESA_CHECKIN, IN_CORSO, CONCLUSA, CANCELLATA
}

// 2. CLASSE ASTRATTA PERSONA (Ereditarietà)
abstract class Persona {
    protected String nome;
    protected String cognome;
    protected String codiceFiscale;

    public Persona(String nome, String cognome, String codiceFiscale) {
        this.nome = nome;
        this.cognome = cognome;
        this.codiceFiscale = codiceFiscale;
    }

    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
    public String getCodiceFiscale() { return codiceFiscale; }
    
    public abstract String getDettagli();
}

// 3. CLASSE CLIENTE
class Cliente extends Persona {
    private String email;
    private String telefono;
    private int numeroSoggiorni;

    public Cliente(String nome, String cognome, String cf, String email, String telefono) {
        super(nome, cognome, cf);
        this.email = email;
        this.telefono = telefono;
        this.numeroSoggiorni = 0;
    }

    public void incrementaSoggiorni() { this.numeroSoggiorni++; }
    public boolean isClienteFidelizzato() { return numeroSoggiorni >= 5; }

    @Override
    public String getDettagli() {
        return String.format("Cliente: %s %s | CF: %s | Email: %s | Telefono: %s | Soggiorni: %d", 
                nome, cognome, codiceFiscale, email, telefono, numeroSoggiorni);
    }
}

// 4. CLASSE STANZA
class Stanza {
    private String numero;
    private int piano;
    private TipoStanza tipo;
    private double prezzoNotte;
    private StatoStanza stato;

    public Stanza(String numero, int piano, TipoStanza tipo, double prezzoNotte) {
        this.numero = numero;
        this.piano = piano;
        this.tipo = tipo;
        this.prezzoNotte = prezzoNotte;
        this.stato = StatoStanza.LIBERA;
    }

    public String getNumero() { return numero; }
    public TipoStanza getTipo() { return tipo; }
    public double getPrezzoNotte() { return prezzoNotte; }
    public StatoStanza getStato() { return stato; }
    public void setStato(StatoStanza stato) { this.stato = stato; }

    @Override
    public String toString() {
        return String.format("Stanza %s (Piano %d) - %s | Prezzo: %.2f€ | Stato: %s", 
                numero, piano, tipo, prezzoNotte, stato);
    }
}

// 5. SERVIZI EXTRA
class ServizioExtra {
    private String descrizione;
    private double costo;

    public ServizioExtra(String descrizione, double costo) {
        this.descrizione = descrizione;
        this.costo = costo;
    }
    public double getCosto() { return costo; }
    public String getDescrizione() { return descrizione; }
}

// 6. CLASSE PRENOTAZIONE E FATTURAZIONE
class Prenotazione {
    private String id;
    private Cliente cliente;
    private Stanza stanza;
    private LocalDate dataArrivo;
    private LocalDate dataPartenza;
    private StatoPrenotazione stato;
    private List<ServizioExtra> servizi;

    public Prenotazione(Cliente cliente, Stanza stanza, LocalDate dataArrivo, LocalDate dataPartenza) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.cliente = cliente;
        this.stanza = stanza;
        this.dataArrivo = dataArrivo;
        this.dataPartenza = dataPartenza;
        this.stato = StatoPrenotazione.ATTESA_CHECKIN;
        this.servizi = new ArrayList<>();
    }

    public String getId() { return id; }
    public Stanza getStanza() { return stanza; }
    public Cliente getCliente() { return cliente; }
    public StatoPrenotazione getStato() { return stato; }
    public void setStato(StatoPrenotazione stato) { this.stato = stato; }

    public void aggiungiServizio(ServizioExtra s) { this.servizi.add(s); }

    public long getNumeroNotti() {
        return ChronoUnit.DAYS.between(dataArrivo, dataPartenza);
    }

    public double calcolaTotale() {
        double totaleStanza = getNumeroNotti() * stanza.getPrezzoNotte();
        double totaleServizi = servizi.stream().mapToDouble(ServizioExtra::getCosto).sum();
        double totale = totaleStanza + totaleServizi;
        
        // Sconto fedeltà del 10%
        if (cliente.isClienteFidelizzato()) {
            totale = totale * 0.90;
        }
        return totale;
    }

    public void stampaFattura() {
        System.out.println("\n========== FATTURA ==========");
        System.out.println("ID Prenotazione: " + id);
        System.out.println("Cliente: " + cliente.getNome() + " " + cliente.getCognome());
        System.out.println("Stanza: " + stanza.getNumero() + " (" + stanza.getTipo() + ")");
        System.out.println("Periodo: " + dataArrivo + " -> " + dataPartenza + " (" + getNumeroNotti() + " notti)");
        System.out.println("Costo Soggiorno: €" + (getNumeroNotti() * stanza.getPrezzoNotte()));
        
        if (!servizi.isEmpty()) {
            System.out.println("\nServizi Extra:");
            for (ServizioExtra s : servizi) {
                System.out.println("- " + s.getDescrizione() + ": €" + s.getCosto());
            }
        }
        
        if (cliente.isClienteFidelizzato()) {
            System.out.println("\n*** APPLICATO SCONTO FEDELTA' 10% ***");
        }
        
        System.out.println("-----------------------------");
        System.out.println("TOTALE DA PAGARE: €" + String.format("%.2f", calcolaTotale()));
        System.out.println("=============================\n");
    }
}

// 7. IL GESTORE CENTRALE (La "Reception" logica)
class GestoreHotel {
    private String nomeHotel;
    private String indirizzo;
    private int stelle;
    private Map<String, Stanza> stanze;
    private Map<String, Cliente> clienti;
    private List<Prenotazione> storicoPrenotazioni;
    private double fatturatoTotale;

    public GestoreHotel(String nomeHotel, String indirizzo, int stelle) {
        this.nomeHotel = nomeHotel;
        this.indirizzo = indirizzo;
        this.stelle = stelle;
        this.stanze = new HashMap<>();
        this.clienti = new HashMap<>();
        this.storicoPrenotazioni = new ArrayList<>();
        this.fatturatoTotale = 0.0;
    }

    public String getNomeHotel() { return nomeHotel; }
    public double getFatturatoTotale() { return fatturatoTotale; }

    public void aggiungiStanza(Stanza s) { stanze.put(s.getNumero(), s); }
    public void aggiungiCliente(Cliente c) { clienti.put(c.getCodiceFiscale(), c); }
    public void aggiungiPrenotazione(Prenotazione p) { storicoPrenotazioni.add(p); }

    public Cliente trovaCliente(String cf) { return clienti.get(cf.toUpperCase()); }

    public Stanza trovaStanzaDisponibile(TipoStanza tipo, LocalDate arrivo, LocalDate partenza) {
        // Logica semplificata: cerca una stanza del tipo richiesto che non sia occupata in questo esatto momento
        // In un gestionale reale si incrociano le date delle varie prenotazioni
        for (Stanza s : stanze.values()) {
            if (s.getTipo() == tipo && s.getStato() == StatoStanza.LIBERA) {
                return s;
            }
        }
        return null;
    }

    public void effettuaCheckIn(String idPrenotazione) {
        for (Prenotazione p : storicoPrenotazioni) {
            if (p.getId().equalsIgnoreCase(idPrenotazione) && p.getStato() == StatoPrenotazione.ATTESA_CHECKIN) {
                p.setStato(StatoPrenotazione.IN_CORSO);
                p.getStanza().setStato(StatoStanza.OCCUPATA);
                System.out.println("Check-in completato con successo per la stanza " + p.getStanza().getNumero());
                return;
            }
        }
        System.out.println("Errore: Prenotazione non trovata o non idonea per il Check-in.");
    }

    public void effettuaCheckOut(String numeroStanza) {
        Prenotazione pAttiva = trovaPrenotazioneAttivaPerStanza(numeroStanza);
        if (pAttiva != null) {
            pAttiva.setStato(StatoPrenotazione.CONCLUSA);
            pAttiva.getStanza().setStato(StatoStanza.IN_PULIZIA); // La stanza va pulita!
            pAttiva.getCliente().incrementaSoggiorni(); // Aumenta i soggiorni per la fidelity
            
            pAttiva.stampaFattura();
            this.fatturatoTotale += pAttiva.calcolaTotale();
            System.out.println("Check-out completato. Stanza " + numeroStanza + " da pulire.");
        } else {
            System.out.println("Nessuna prenotazione attiva trovata per la stanza " + numeroStanza);
        }
    }

    public Prenotazione trovaPrenotazioneAttivaPerStanza(String numeroStanza) {
        for (Prenotazione p : storicoPrenotazioni) {
            if (p.getStanza().getNumero().equals(numeroStanza) && p.getStato() == StatoPrenotazione.IN_CORSO) {
                return p;
            }
        }
        return null;
    }

    public void cambiaStatoStanza(String numero, int opzione) {
        Stanza s = stanze.get(numero);
        if (s == null) {
            System.out.println("Stanza non esistente.");
            return;
        }
        if (s.getStato() == StatoStanza.OCCUPATA) {
            System.out.println("Impossibile modificare: Stanza attualmente occupata da un cliente.");
            return;
        }
        switch(opzione) {
            case 1 -> s.setStato(StatoStanza.IN_PULIZIA);
            case 2 -> s.setStato(StatoStanza.LIBERA);
            case 3 -> s.setStato(StatoStanza.IN_MANUTENZIONE);
            default -> System.out.println("Opzione non valida.");
        }
        System.out.println("Stato stanza " + numero + " aggiornato a: " + s.getStato());
    }

    public void mostraStatoStanze() {
        System.out.println("\n--- STATO STANZE ---");
        for (Stanza s : stanze.values()) {
            System.out.println(s);
        }
    }

    public void mostraClienti() {
        System.out.println("\n--- ANAGRAFICA CLIENTI ---");
        for (Cliente c : clienti.values()) {
            System.out.println(c.getDettagli());
        }
    }
}

// 8. UTILITIES E VALIDATORI
class Validatore {
    public static boolean validaEmail(String email) {
        String regex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        if (Pattern.matches(regex, email)) return true;
        System.out.println("Formato email non valido.");
        return false;
    }

    public static boolean validaCodiceFiscale(String cf) {
        if (cf.length() == 16) return true;
        System.out.println("Il Codice Fiscale deve essere di 16 caratteri.");
        return false;
    }
}