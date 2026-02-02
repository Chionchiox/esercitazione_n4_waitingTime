/**
 * La classe {@code SanzioneAmbientale} descrive le proprietà di una sanzione ambientale
 * Gli attributi sono:
 *  * <ul>
 *  *     <li><b>Importo</b> => L'importo che va pagato</li>
 *  *     <li><b>Descrizione</b> => Una breve descrizione della sanzione</li>
 *  *     <li><b>Data</b> => Il giorno in cui è stata effettuata la sanzione</li>
 *  *     <li><b>Pagata</b> => Se la sanzione è stata pagata o no</li>
 *  * </ul>
 */
public class SanzioneAmbientale {
    private final float importo;
    private final String descrizione;
    private final String data;
    private final boolean pagata;

    /**
     * Costruttore della classe {@code SanzioneAmbientale}
     * @param importo l'importo che va pagato
     * @param descrizione la descrizione della sanzione
     * @param data la data in cui è stata effettuata la sanzione
     */
    public SanzioneAmbientale(float importo, String descrizione, String data) {
        this.importo = importo;
        this.descrizione = descrizione;
        this.data = data;
        this.pagata = false;
    }

    /* getters */
    public float getImporto() {return this.importo;}
    public String getDescrizione() {return this.descrizione;}
    public String getData() {return this.data;}
    public boolean isPagata() {return this.pagata;}

    @Override
    public String toString() {
        return "SanzioneAmbientale{" +
                "importo=" + importo +
                ", descrizione='" + descrizione + '\'' +
                ", data='" + data + '\'' +
                ", pagata=" + pagata +
                '}';
    }
}
