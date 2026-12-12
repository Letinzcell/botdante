package com.danbdi.config;

import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; //così possiamo loggare messaggi di errore o informazioni

import java.io.IOException; //gestire errori di input/output
import java.io.InputStream; //per leggere il file di configurazione
import java.util.Properties; //per gestire le proprietà del file di configurazione
/*.properties è un file di configurazione in formato di testo che memorizza dati in coppie chiave-valore (chiave=valore). 
Si gestisce tramite la classe java.util.Properties, utile per separare i dati variabili (come i parametri di connessione al database) dal codice sorgente */
public class BotConfig {
    private static final Logger logger = LoggerFactory.getLogger(BotConfig.class); //logger per la classe BotConfig
    private static final String CONFIG_FILE = "config.properties";
    private static final Properties properties = new Properties(); //crea un oggetto Properties per gestire il botToken

    static {
        try (InputStream input = BotConfig.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) { //apre il file di configurazione come stream
            if (input == null) { //se il file non viene trovato, logga un errore
                logger.error("Configuration file {} not found!", CONFIG_FILE);
            } else { //se il file viene trovato, carica le proprietà, cioè il botToken, e logga un messaggio di conferma
                properties.load(input);
                logger.info("Configuration loaded from {}", CONFIG_FILE);
            }
        } catch (IOException ex) { //se si verifica un errore durante la lettura del file, logga un messaggio di errore
            logger.error("Error loading configuration file: ", ex);
        }
    }

    public static String getBotToken() { //metodo per ottenere il botToken dal file di configurazione, in modo da non far accedere direttamente 
    // al file di configurazione da altre classi, ma solo tramite questo metodo
        String environmentToken = System.getenv("BOT_TOKEN");
        if (environmentToken != null && !environmentToken.isBlank()) { //se il botToken è presente come variabile d'ambiente, lo restituisce, altrimenti restituisce quello presente nel file di configurazione
            return environmentToken;
        }
        return properties.getProperty("botToken");
    } 
}