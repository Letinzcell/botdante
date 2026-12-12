package com.danbdi.mercato;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


//è un arraylist di merce che deve essere inizializzato nel main dandogli il file json da leggere
public class mercato {
    private List<merce> lista;
    private String filePath;
    
    //costruttore che prende il percorso del file json come parametro
    public mercato(String filePath) {
        this.filePath = filePath;
        this.lista = new ArrayList<>();
         Gson gson = new Gson();
        try (FileReader reader = new FileReader(this.getFilePath())) {
            JsonElement jsonElement = JsonParser.parseReader(reader);
            if (jsonElement.isJsonArray()) {
                JsonArray jsonArray = jsonElement.getAsJsonArray();
                for (JsonElement element : jsonArray) {
                    merce prodotto = gson.fromJson(element, merce.class);
                    this.aggiungiMerce(prodotto);
                }
            } else {
                System.out.println("Il file JSON non contiene un array.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //metodi get e set
    public List<merce> getLista() {
        return lista;
    }
    public String getFilePath() {
        return filePath;
    }

    public void setLista(List<merce> lista) {
        this.lista = lista;
    }

    //metodo per modificare la quantità di un prodotto nel mercato
    public synchronized String acquistaProdotto(String nome, int buy){ //sincronizzato in modo che non entrino più thread contemporaneamente a modificare la lista
        merce prodottoTrovato = null;
        for(merce prodotto : lista){
            if(prodotto.getNome().equalsIgnoreCase(nome)){      // Confronto dei nomi ignorando maiuscole e minuscole, trova il prodotto
                prodottoTrovato = prodotto;
                break; //ferma il ciclo una volta trovato il prodotto
            }
        }
        //controlli
        if(prodottoTrovato == null){
            return "Il prodotto " + nome + " non è disponibile nel mercato.";
        }
        if(prodottoTrovato.getQuantita() < buy){
                return "Non ci sono abbastanza prodotti disponibili, per favore inserire una quantità valida.";
        }

        //operazione di acquisto
        prodottoTrovato.setQuantita(prodottoTrovato.getQuantita() - buy);
        String MessaggioEsito = "Hai acquistato " + buy + " unità di " + prodottoTrovato.getNome() + ".";

        //controllo prodotto esaurito
        if(prodottoTrovato.getQuantita() == 0){
            lista.remove(prodottoTrovato);
            MessaggioEsito += " Il prodotto " + prodottoTrovato.getNome() + " è esaurito e rimosso dal mercato.";
        }
        //salvo della lista
        salvaLista();

        //ritorno messaggio esito da stampare col bot
        return MessaggioEsito;
    }

    //metodo per salvare la lista nel file json
    public void salvaLista() {
        Gson gson = new Gson();
        try (FileWriter writer = new FileWriter(this.getFilePath())) {
            gson.toJson(lista, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //metodi per aggiungere e rimuovere prodotti dalla lista
    public void aggiungiMerce(merce prodotto) {
        lista.add(prodotto);
    }

    public void rimuoviMerce(merce prodotto) {
        lista.remove(prodotto);
    }

    //metodo per stampare la lista dei prodotti nel mercato
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (merce prodotto : lista) {
            sb.append(prodotto.toString()).append("\n");
        }
        return sb.toString();
    }
    

}
