import java.util.ArrayList;

/**
 * La classe {@code Azienda} descrive gli attributi e i comportamenti di un azienda <br>
 * Gli attributi sono:
 * <ul>
 *     <li><b>Nome</b> => Il nome dell'azienda</li>
 *     <li><b>RagioneSociale</b> => Una breve descrizione dell'azienda</li>
 *     <li><b>Settore</b> => Il settore in cui opera l'azienda</li>
 *     <li><b>Provincia</b> => La provincia in cui risiede la sede dell'azienda</li>
 *     <li><b>IniziativeSociali</b> => Le {@link IniziativaSociale} intraprese dall'azienda</li>
 *     <li><b>Certificato</b> => Il {@link Certificato} dell'azienda</li>
 *     <li><b>SanzioniAmbientali</b> => Le {@link SanzioneAmbientale} dell'azienda</li>
 * </ul>
 */
public class Azienda {
    private String nome;
    private String ragioneSociale;
    private String settore;
    private String provincia;
    private ArrayList<IniziativaSociale> iniziativeSociali = new ArrayList<>();
    private Certificato certificato;
    private ArrayList<SanzioneAmbientale> sanzioniAmbientali = new ArrayList<>();

    /**
     * Costruttore della classe {@code Azienda}
     * @param nome nome dell'azienda
     * @param ragioneSociale ragione sociale dell'azienda
     * @param settore settore in cui opera l'azienda
     * @param provincia provincia nella quale risiede l'azienda
     * @param certificato certificato ambientale dell'azienda
     */
    public Azienda(String nome, String ragioneSociale, String settore, String provincia, Certificato certificato) {
        this.nome = nome;
        this.ragioneSociale = ragioneSociale;
        this.settore = settore;
        this.provincia = provincia;
        this.certificato = certificato;
    }

    /**
     * Costruttore della classe {@code Azienda}
     * @param nome nome dell'azienda
     * @param ragioneSociale ragione sociale dell'azienda
     * @param settore settore in cui opera l'azienda
     * @param provincia provincia nella quale risiede l'azienda
     * @param certificato certificato ambientale dell'azienda
     * @param iniziativeSociali elenco delle iniziative sociali intraprese dall'azienda
     * @param sanzioniAmbientali elenco delle sanzioni ambientali prese dall'azienda
     */
    public Azienda(String nome, String ragioneSociale, String settore, String provincia, Certificato certificato, ArrayList<IniziativaSociale> iniziativeSociali, ArrayList<SanzioneAmbientale> sanzioniAmbientali) {
        this.nome = nome;
        this.ragioneSociale = ragioneSociale;
        this.settore = settore;
        this.provincia = provincia;
        this.certificato = certificato;
        this.iniziativeSociali = iniziativeSociali;
        this.sanzioniAmbientali = sanzioniAmbientali;
    }

    /* getters */
    public String getNome() {return this.nome;}
    public String getRagioneSociale() {return this.ragioneSociale;}
    public String getSettore() {return this.settore;}
    public String getProvincia() {return this.provincia;}
    public Certificato getCertificato() {return this.certificato;}

    /* setters */
    public void setNome(String nome){this.nome = nome;}
    public void setRagioneSociale(String ragioneSociale){this.ragioneSociale = ragioneSociale;}
    public void setSettore(String settore) {this.settore = settore;}
    public void setProvincia(String provincia) {this.provincia = provincia;}
    public void setIniziativeSociali(ArrayList<IniziativaSociale> iniziativeSociali) {this.iniziativeSociali = iniziativeSociali;}
    public void setCertificato(Certificato certificato) {this.certificato = certificato;}
    public void setSanzioneAmbientale(ArrayList<SanzioneAmbientale> sanzioneAmbientale) {this.sanzioniAmbientali = sanzioneAmbientale;}

    /* INIZIATIVE SOCIALI */
    public void addIniziativaSociale(IniziativaSociale is){
        iniziativeSociali.add(is);
    }

    /**
     * Legge l'elenco di iniziative sociali
     * @return Stringa con tutte le {@link IniziativaSociale} concatenate
     */
    public String leggiIniziativeSociali(){
        StringBuilder sb = new StringBuilder();
        for(IniziativaSociale el : iniziativeSociali) {
            sb.append(el.toString()).append('\n');
        }
        return sb.toString();
    }

    public void rmIniziativeSociale(String nome){
        try{iniziativeSociali.remove(nome);}
        catch (Exception e){System.out.println("Iniziativa non trovata.");}
    }

    /* SANZIONI AMBIENTALI */
    public void addSanzioneAmbientale(SanzioneAmbientale sa){
        sanzioniAmbientali.add(sa);
    }

    public void rmSanzioneAmbientale(String nome){
        try{sanzioniAmbientali.remove(nome);}
        catch (Exception e){System.out.println("Sanzione non trovata.");}
    }

    /**
     * Legge l'elenco di sanzioni ambientali
     * @return Stringa con tutte le {@link SanzioneAmbientale} concatenate
     */
    public String leggiSazioniAmbientali(){
        StringBuilder sb = new StringBuilder();
        for(SanzioneAmbientale el : sanzioniAmbientali) {
            sb.append(el.toString()).append('\n');
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Azienda{" +
                "nome='" + nome + '\'' +
                ", ragioneSociale='" + ragioneSociale + '\'' +
                ", settore='" + settore + '\'' +
                ", provincia='" + provincia + '\'' +
                ", iniziativeSociali=" + leggiIniziativeSociali() +
                ", certificato=" + certificato +
                ", sanzioneAmbientale=" + leggiSazioniAmbientali() +
                '}';
    }
}
