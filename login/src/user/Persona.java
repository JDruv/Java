package user;

public class Persona {

    String nome;
    String cognome;
    String email;
    Integer numero;
    String passwordHash;

    public Persona(String nome, String cognome, String email, Integer numero, String passwordHash) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.numero = numero;
        this.passwordHash = passwordHash;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getEmail() {
        return email;
    }

    public Integer getNumero() {
        return numero;
    }

    public String getPassword() {
        return passwordHash;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public String toString() {
        return "Profilo di " + this.nome + " {" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", email='" + email + '\'' +
                ", numero=" + numero +
                ", passwordHash='" + passwordHash + '\'' +
                '}';
    }
}
