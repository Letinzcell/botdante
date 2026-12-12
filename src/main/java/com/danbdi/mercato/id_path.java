package com.danbdi.mercato;

import java.util.HashMap;
import java.util.Map;

public class id_path {
    private static Map<String, String> idToPathMap = new HashMap<>();

    public id_path() {
        // Inizializza la mappa con gli ID e i percorsi corrispondenti
        idToPathMap.put("1535376599229145259", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\lista1.json"); //test server mio
        
        //id del server grv
        //Solarthia
        idToPathMap.put("1197149060793110588", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_heria.json"); 
        idToPathMap.put("1197152055702327467", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_floren.json"); 
        //Lorathia
        idToPathMap.put("1207663411975159858", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_eishad.json");
        idToPathMap.put("1207664430763221023", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_stormdurf.json");
        //Linew
        idToPathMap.put("1207664879238914089", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_nero.json");
        idToPathMap.put("1207665261449322496", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_schiavi.json");
        idToPathMap.put("1547999254448971816", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_monti_bagnati.json");
        //Nisandra
        idToPathMap.put("1207665618153902100", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_elundir.json");
        //Wunderwelt
        idToPathMap.put("1214519812391313409", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_rarita.json");
        idToPathMap.put("1214519346840469504", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_meraviglie.json");
        idToPathMap.put("1529880236517363922", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_capitale.json");
        //Etilia
        idToPathMap.put("1529880556005752912", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_marittimi.json");
        idToPathMap.put("1529880674834579516", "C:\\Users\\MSI\\Desktop\\Progetti JAVA\\botdante\\src\\main\\java\\com\\danbdi\\liste\\mercato_nero_marmo.json");
        // Aggiungi altri ID e percorsi secondo necessità
    }

    public static String getPathById(String id) {
        return idToPathMap.get(id);
    }
}
