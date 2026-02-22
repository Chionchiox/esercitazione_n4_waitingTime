import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.io.*;
import java.util.ArrayList;

/**
 * La classe {@code Lettore} contiene i metodi per leggere un file json <br>
 * Implementa l'interfaccia {@link Runnable}
 */
public class Lettore implements Runnable{
    private final File file;
    private final Gson gson;

    /**
     * Costruttore della classe {@code Lettore}
     * @param percorso il percorso del file da leggere
     */
    public Lettore(String percorso) {
        this.file = new File(percorso);
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    /**
     * Metodo per leggere il contenuto del file Json
     * @return un arraylist di {@link Azienda}
     */
    public ArrayList<Azienda> leggiFileJson() {
        synchronized(FileLock.LOCK)
        {
            try (BufferedReader reader = new BufferedReader((new FileReader(file)))) {
                Type type = new TypeToken<ArrayList<Azienda>>() {}.getType(); // {} crea una classe anonima che estende TypeToken<List<Azienda> e Gson legge il tipo generico
                return gson.fromJson(reader, type);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public Azienda leggiFileJsonSingle() {
        synchronized(FileLock.LOCK){
            try (BufferedReader reader = new BufferedReader((new FileReader(file)))) {
                return gson.fromJson(reader, Azienda.class);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /**
     * Metodo per avviare il thread {@code Lettore}
     */
    @Override
    public void run() {
        ArrayList<Azienda> aziende = leggiFileJson();
        System.out.println(aziende);
    }
}
