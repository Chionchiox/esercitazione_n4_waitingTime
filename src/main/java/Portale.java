import java.util.ArrayList;

public class Portale {
    public void main(String[] args)
    {
        Certificato c1 = new Certificato(1, 2, 3);
        Certificato c2 = new Certificato(3, 4, 5);

        ArrayList<IniziativaSociale> iniziativeSociali = new ArrayList<>();
        ArrayList<SanzioneAmbientale> sanzioneAmbientale = new ArrayList<>();
        iniziativeSociali.add(new IniziativaSociale("Blabblab", "Pulizia strade", "22/11/2006", 7));
        sanzioneAmbientale.add(new SanzioneAmbientale(150, "Macchine operatrici senza filtro di scarico", "23/11/2006"));

        ArrayList<IniziativaSociale> iniziativeSociali_2 = new ArrayList<>();
        ArrayList<SanzioneAmbientale> sanzioneAmbientale_2 = new ArrayList<>();
        iniziativeSociali_2.add(new IniziativaSociale("Clabbclab", "Pulizia Fiumi", "22/11/2020", 31));
        sanzioneAmbientale_2.add(new SanzioneAmbientale(1000, "Gettavano rifiuti in un altro fiume", "2/12/2020"));

        Azienda a1 = new Azienda("BluBlub", "B.B.", "IA", "CZ", c1, iniziativeSociali, sanzioneAmbientale);
        Azienda a2 = new Azienda("CluClub", "C.C.", "Cybersecurity", "PC", c2, iniziativeSociali_2, sanzioneAmbientale_2);

        ArrayList<Azienda> aziende = new ArrayList<>();
        aziende.add(a1);
        aziende.add(a2);

        Scrittore s = new Scrittore("aziende.json", aziende);
        Lettore l = new Lettore("aziende.json");

        Thread ts = new Thread(s);
        Thread tl = new Thread(l);

        ts.start();
        tl.start();

        try{
            ts.join();
            tl.join();
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
