public class Persona {
    
    String nome;
    String cognome;
    int eta;
    String citta;
    String email;
    String telefono;
    String codiceFiscale;

    public Persona(String nome, String cognome, int eta, String citta, String email, String telefono, String codiceFiscale) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
        this.citta = citta;
        this.email = email;
        this.telefono = telefono;
        this.codiceFiscale = codiceFiscale;
    }

       public Persona(String nome, String cognome, String codiceFiscale) {
        this.nome = nome;
        this.cognome = cognome;
        this.codiceFiscale = codiceFiscale;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getEta() {
        return eta;
    }

    public String getCitta() {
        return citta;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    @Override
    public String toString() {
        return  "nome=" + nome + ",\n" +
                "cognome=" + cognome + ",\n" +
                "eta=" + eta + ",\n" +
                "citta=" + citta + ",\n" +
                "email=" + email + ",\n" +
                "telefono=" + telefono + ",\n" +
                "codiceFiscale=" + codiceFiscale + ",\n";
    }

    public String saluta () {
        return "Ciao, mi chiamo " + nome + " " + cognome + " e ho " + eta + " anni.";
    }

    public String eta () {
        return "Ho " + eta + " anni.";
    }


}
