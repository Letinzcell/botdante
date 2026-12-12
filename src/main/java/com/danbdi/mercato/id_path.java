package com.danbdi.mercato;

import java.util.HashMap;
import java.util.Map;

public class id_path {
    private static Map<String, String> idToPathMap = new HashMap<>();

    public id_path() {
        // Inizializza la mappa con gli ID e i percorsi corrispondenti
        idToPathMap.put("ID_CANALE", "PERCORSO_FILE.JSON"); //test server mio
        // Aggiungi altri ID e percorsi secondo necessità
    }

    public static String getPathById(String id) {
        return idToPathMap.get(id);
    }
}
