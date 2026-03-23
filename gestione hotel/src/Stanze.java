public class Stanze {
    String numeroStanza;
    int piano;
    String tipo;
    boolean occupata;

    public Stanze(String numeroStanza, int piano, String tipo, boolean occupata) {
        this.numeroStanza = numeroStanza;
        this.piano = piano;
        this.tipo = tipo;
        this.occupata = occupata;
    }

    public String getNumeroStanza() {
        return numeroStanza;
    }

    public int getPiano() {
        return piano;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean isOccupata() {
        return occupata;
    }

    public void setNumeroStanza(String numeroStanza) {
        this.numeroStanza = numeroStanza;
    }

    public void setPiano(int piano) {
        this.piano = piano;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setOccupata(boolean occupata) {
        this.occupata = occupata;
    }


}
