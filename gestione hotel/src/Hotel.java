
import java.util.ArrayList;

public class Hotel {
    
    String nome;
    String indirizzo;
    int stelle;
    ArrayList<Persona> clienti;
    ArrayList<Stanze> stanze;

    public Hotel(String nome, String indirizzo, int stelle) {
        this.nome = nome;
        this.indirizzo = indirizzo;
        this.stelle = stelle;
        this.clienti = new ArrayList<>();
        this.stanze = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public int getStelle() {
        return stelle;
    }

    public ArrayList<Persona> getClienti() {
        return clienti;
    }

    public ArrayList<Stanze> getStanze() {
        return stanze;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public void setStelle(int stelle) {
        this.stelle = stelle;
    }

    public void addCliente(Persona cliente) {
        this.clienti.add(cliente);
    }

    public void removeCliente(Persona cliente) {
        this.clienti.remove(cliente);
    }

    public void addStanza(Stanze stanza) {
        this.stanze.add(stanza);
    }

    public void removeStanza(Stanze stanza) {
        this.stanze.remove(stanza);
    }

}
