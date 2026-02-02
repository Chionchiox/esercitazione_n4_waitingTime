/**
 * La classe {@code IniziativaSociale} descrive le proprietà di un iniziativa sociale <br>
 * Gli attributi sono:
 * <ul>
 *     <li><b>NomeProgetto</b> => Il nome del progetto</li>
 *     <li><b>Descrizione</b> => Una breve descrizione del progetto</li>
 *     <li><b>DataAvvio</b> => Il giorno in cui è iniziato il progetto</li>
 *     <li><b>DurataGG</b> => La durata in giorni dell'iniziativa</li>
 * </ul>
 */
public class IniziativaSociale {
    private String nomeProgetto;
    private String descrizione;
    private String dataAvvio;
    private int durataGG;

    /**
     * Costruttore della classe {@code IniziativaSociale}
     * @param nomeProgetto il nome del progetto
     * @param descrizione la descrizione dell'iniziativa
     * @param dataAvvio la data di avvio del progetto
     * @param durataGG la durata in giorni dell'iniziativa
     */
    public IniziativaSociale(String nomeProgetto, String descrizione, String dataAvvio, int durataGG){
        this.nomeProgetto = nomeProgetto;
        this.descrizione = descrizione;
        this.dataAvvio = dataAvvio;
        this.durataGG = durataGG;
    }

    /* getters */
    public String getNomeProgetto() {return this.nomeProgetto;}
    public String getDescrizione() {return this.descrizione;}
    public String getDataAvvio() {return this.dataAvvio;}
    public int getDurataGG() {return this.durataGG;}

    /* setters */
    public void setNomeProgetto(String nomeProgetto) {this.nomeProgetto = nomeProgetto;}
    public void setDescrizione(String descrizione) {this.descrizione = descrizione;}
    public void setDataAvvio(String dataAvvio) {this.dataAvvio = dataAvvio;}
    public void setDurataGG(int durataGG) {this.durataGG = durataGG;}

    @Override
    public String toString() {
        return "IniziativaSociale{" +
                "nomeProgetto='" + nomeProgetto + '\'' +
                ", descrizione='" + descrizione + '\'' +
                ", dataAvvio='" + dataAvvio + '\'' +
                ", durataGG=" + durataGG +
                '}';
    }
}
