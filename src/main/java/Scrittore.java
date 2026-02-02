import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.util.ArrayList;

/**
 * La classe {@code Scrittore} contiene i metodi per scrivere su un file json <br>
 * Implementa l'interfaccia {@link Runnable}
 */
public class Scrittore implements Runnable{
    private final File file;
    private final Gson gson;
    private final ArrayList<Azienda> aziende;

    /**
     * Costruttore della classe {@code Scrittore}
     * @param percorso percorso del file da scrivere
     * @param aziende array di {@link Azienda}
     */
    public Scrittore(String percorso, ArrayList<Azienda> aziende) {
        this.file = new File(percorso);
        this.aziende = aziende;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    /**
     * Serve a salvare l'array di aziende sul file Json
     * @param a array di {@link Azienda}
     */
    public void scriviSuFile(ArrayList<Azienda> a) {
        synchronized(FileLock.LOCK)
        {
            try(BufferedWriter bw = new BufferedWriter(new FileWriter(file)))
            {
                gson.toJson(a, bw);
            } catch (IOException e)
            {
                e.printStackTrace();
            }
        }
    }

    /**
     * Metodo per avviare il thread {@code Scrittore}
     */
    @Override
    public void run() {
        scriviSuFile(aziende);
    }
}
