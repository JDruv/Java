
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        // programma inventario

        Scanner scanner = new Scanner(System.in);
        ArrayList<Prodotto> inventario = new ArrayList<>();

        //test
        //visualizzaInventario(inventario, true);
        boolean esci = true;

        do {
            System.out.println("----- MENU PRINCIPALE -----");
            System.out.println("1. Visualizza inventario");
            System.out.println("2. Aggiungi un prodotto");
            System.out.println("3. Rimuovi un prodotto");
            System.out.println("4. aggiorna un prodotto");
            System.out.println("5. visuallizza un prodotto specifico");
            System.out.println("6. Salva l'inventario (Inventario.txt");
            System.out.println("7. esci");
            System.out.print("Scegli un'opzione: ");
            int scelta = scanner.nextInt();

            switch (scelta) {
                case 1:
                    visualizzaInventario(inventario, true);
                    break;
                case 2:
                    aggiungiProdotto(inventario, scanner);
                    break;
                case 3:
                    rimuoviProdotto(inventario, scanner);
                    break;
                case 4:
                    datoDaAggiornare(inventario, scanner);
                    break;
                case 5:
                    visualizzaProdottoSpecifico(inventario, scanner);
                    break;
                case 6:
                    salvaSuFile(inventario);
                case 7:
                    esci = false;
                    System.exit(0);
                    scanner.close();
                    break;
                default:
                    System.err.println("Inserisci un'opzione valida");
                    break;

            }
        } while (esci);

    }

    public static class Prodotto {

        private String nomeProdotto;
        private String categoria;
        private int quantita;
        private double prezzo;

        public Prodotto(String nomeProdotto, String categoria, int quantita, double prezzo) {
            this.nomeProdotto = nomeProdotto;
            this.categoria = categoria;
            this.quantita = quantita;
            this.prezzo = prezzo;
        }

        public String getNomeProdotto() {
            return nomeProdotto;
        }

        public String getCategoria() {
            return categoria;
        }

        public int getQuantita() {
            return quantita;
        }

        public double getPrezzo() {
            return prezzo;
        }

        public void setNomeProdotto(String nomeProdotto) {
            this.nomeProdotto = nomeProdotto;
        }

        public void setCategoria(String categoria) {
            this.categoria = categoria;
        }

        public void setQuantita(int quantita) {
            this.quantita = quantita;
        }

        public void setPrezzo(double prezzo) {
            this.prezzo = prezzo;
        }

        public String toString() {
            return "Nome: " + nomeProdotto + ", Categoria: " + categoria + ", Quantità: " + quantita + ", Prezzo: " + prezzo;
        }

    }

    public enum Campo {
        NOME,
        CATEGORIA,
        QUANTITA,
        PREZZO,
        TUTTI
    }

    public static void aggiungiProdotto(ArrayList<Prodotto> inventario, Scanner scanner) {

        int numProdotti;
        String nome;
        String categoria;
        int quantita;
        double prezzo;

        System.out.println("quanti prodotti vuoi aggiungere?");
        numProdotti = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < numProdotti; i++) {
            System.out.println("Prodotto N." + (i + 1));
            System.out.println("Nome prodotto : ");
            nome = scanner.nextLine();
            System.out.println("Categoria Prodotto : ");
            categoria = scanner.nextLine();
            System.out.println("Quantita' prodotto : ");
            quantita = scanner.nextInt();
            System.out.println("Prezzo Prodotto : ");
            prezzo = scanner.nextDouble();
            scanner.nextLine();
            inventario.add(new Prodotto(nome, categoria, quantita, prezzo));
        }

        System.out.println(numProdotti + " Prodotti aggiunti all'inventario!");
    }

    public static void visualizzaInventario(ArrayList<Prodotto> inventario, Boolean b) {
        int cont = 0;
        if (b) {
            System.out.println("\n---- VISUALIZZA INVENTARIO ----\n");
            if (inventario.isEmpty()) {
                System.out.println("L'inventario è vuoto.");
            } else {
                for (Prodotto p : inventario) {
                    System.out.println("Prodotto N." + cont + " : " + p.toString());
                    cont++;
                }
            }
        } else {
            for (Prodotto p : inventario) {
                System.out.println("Prodotto (ID) " + cont + " : " + p.toString());
                cont++;
            }
        }
    }

    public static void rimuoviProdotto(ArrayList<Prodotto> inventario, Scanner scanner) {

        int idProdotto;
        System.out.println("\nScegli l'id (es : 2) del prodotto da eliminare");
        visualizzaInventario(inventario, false);
        idProdotto = scanner.nextInt();
        inventario.remove(idProdotto);
        System.out.println("Prodotto con ID " + idProdotto + " eliminato!");

    }

    public static void datoDaAggiornare(ArrayList<Prodotto> inventario, Scanner scanner) {

        int id;
        boolean bool = true;
        while (bool) {
            System.out.println("\nScegli l'id (es : 2) del prodotto da aggiornare");
            visualizzaInventario(inventario, false);
            id = scanner.nextInt();
            scanner.nextLine();

            if (id < 0 || id >= inventario.size()) {
                System.err.println("Errore: il Prodotto non esiste all'indice " + id);
                return;
            }

            System.out.println("quale campo vuoi modificare? \n 1. nome\n 2. categoria\n 3. quantita\n 4. prezzo\n 5. tutti i campi\n 0. esci");

            int scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {

                case 1:
                    System.out.println("Inserisci un nuovo nome");
                    String nuovoNome = scanner.nextLine();
                    aggiornaProdotto(inventario, Campo.NOME, nuovoNome, id);
                    break;

                case 2:
                    System.out.println("Inserisci nuova categoria");
                    String nuovaCategoria = scanner.nextLine();
                    aggiornaProdotto(inventario, Campo.CATEGORIA, nuovaCategoria, id);
                    break;

                case 3:
                    System.out.println("Inserisci una nuova quantita");
                    int nuovaQuantita = scanner.nextInt();
                    scanner.nextLine();
                    aggiornaProdotto(inventario, Campo.QUANTITA, nuovaQuantita, id);
                    break;

                case 4:
                    System.out.println("Inserisci nuovo numero");
                    double nuovoPrezzo = scanner.nextDouble();
                    scanner.nextLine();
                    aggiornaProdotto(inventario, Campo.PREZZO, nuovoPrezzo, id);
                    break;

                case 5:
                    System.out.println("Inserisci nuovo nome");
                    String nome = scanner.nextLine();
                    System.out.println("Inserisci nuova categoria");
                    String cg = scanner.nextLine();
                    System.out.println("Inserisci nuova quantita");
                    int q = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Nuovo prezzo");
                    double p = scanner.nextDouble();
                    scanner.nextLine();
                    Prodotto nuovoProdotto = new Prodotto(nome, cg, q, p);
                    aggiornaProdotto(inventario, Campo.TUTTI, nuovoProdotto, id);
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

    public static void aggiornaProdotto(ArrayList<Prodotto> inventario, Campo c, String nuovoDato, int id) {

        inventario.get(id);

        switch (c) {

            case NOME:
                Prodotto Pnome = inventario.get(id);
                Pnome.setNomeProdotto(nuovoDato);
                System.out.println("nome aggiornato!");
                break;
            case CATEGORIA:
                Prodotto Pcategoria = inventario.get(id);
                Pcategoria.setCategoria(nuovoDato);
                System.out.println("categoria aggiornato!");
                break;
        }

    }

    public static void aggiornaProdotto(ArrayList<Prodotto> inventario, Campo c, int nuovoDato, int id) {
        if (c == Campo.QUANTITA) {
            inventario.get(id).setQuantita(nuovoDato);
            System.out.println("quantita aggiornato!");
        }
    }

    public static void aggiornaProdotto(ArrayList<Prodotto> inventario, Campo c, double nuovoDato, int id) {
        if (c == Campo.PREZZO) {
            inventario.get(id).setPrezzo(nuovoDato);
            System.out.println("prezzo aggiornato!");
        }
    }

    public static void aggiornaProdotto(ArrayList<Prodotto> inventario, Campo c, Prodotto nuovoProdotto, int id) {
        inventario.get(id);
        inventario.set(id, nuovoProdotto);
        System.out.println("prodotto aggiornato!");
    }

    public static void visualizzaProdottoSpecifico(ArrayList<Prodotto> inventario, Scanner scanner) {

        int scelta;
        boolean bool = true;
        while (bool) {
            System.out.println("\n visualizza per\n 1. categoria\n 2. quantita\n 3. prezzo (dal piu basso al piu alto)\n 0. esci");
            scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {

                case 1:
                    System.out.println("Inserisci categoria da cercare:");
                    String cg = scanner.nextLine();
                    boolean trovato = false;
                    System.out.println("\n--- RISULTATI PER LA CATEGORIA: " + cg.toUpperCase() + " ---");

                    for (Prodotto p : inventario) {
                        if (p.getCategoria().equalsIgnoreCase(cg)) {
                            System.out.println(p.toString());
                            trovato = true;
                        }
                    }
                    if (!trovato) {
                        System.out.println("Nessun prodotto trovato in questa categoria.");
                    }
                    break;

                case 2:
                    System.out.println("Inserisci quantita da cercare:");
                    int q = scanner.nextInt();
                    scanner.nextLine();
                    boolean trovatoQ = false;
                    System.out.println("\n--- RISULTATI PER LA QUANTITA : " + q + " ---");

                    for (Prodotto p : inventario) {
                        if (p.getQuantita() == q) {
                            System.out.println(p.toString());
                            trovatoQ = true;
                        }
                    }
                    if (!trovatoQ) {
                        System.out.println("Nessun prodotto trovato in questa quantita.");
                    }
                    break;

                case 3:
                    System.out.println("Inserisci prezzo minimo:");
                    double p = scanner.nextDouble();
                    scanner.nextLine();
                    ArrayList<Prodotto> risultati = new ArrayList<>();
                    for (Prodotto pp : inventario) {
                        if (pp.getPrezzo() >= p) {
                            risultati.add(pp);
                        }
                    }
                    if (risultati.isEmpty()) {
                        System.out.println("Nessun prodotto trovato con prezzo >= " + p);
                    } else {
                        risultati.sort(Comparator.comparingDouble(Prodotto::getPrezzo));
                        System.out.println("\n--- RISULTATI PER PREZZO >= " + p + " (Dal più economico) ---");
                        for (Prodotto ris : risultati) {
                            System.out.println(ris.toString());
                        }
                    }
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

    public static void salvaSuFile(ArrayList<Prodotto> inventario) {
        String nomeFile = "inventario.txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile))) {
            for (Prodotto p : inventario) {
                writer.println(p.getNomeProdotto() + "," + 
                               p.getCategoria() + "," + 
                               p.getQuantita() + "," + 
                               p.getPrezzo());
            }
            
            System.out.println("\nInventario salvato con successo nel file: " + nomeFile);

        } catch (IOException e) {
            System.err.println("\nErrore durante il salvataggio del file: " + e.getMessage());
        }
    }
}
