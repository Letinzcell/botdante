package com.danbdi.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.entities.Message.Attachment;

import com.google.gson.*;

import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.nio.charset.StandardCharsets;
import com.google.gson.reflect.TypeToken;

import com.danbdi.mercato.*;

public class AggiornaCommand implements Command {
    @Override
    public String getName() {
        return "aggiorna";
    }

    @Override
    public String getDescription() {
        return "Aggiorna il mercato con un nuovo file JSON";
    }

    @Override
    public void executeSlash(SlashCommandInteractionEvent event) {
        OptionMapping fileOption = event.getOption("file_json"); // Ottieni l'opzione del file JSON dal comando slash
        String id = event.getChannel().getId(); // Prendo l'ID del canale in cui è stato eseguito il comando
        String filePath = id_path.getPathById(id); // Usa id_path per ottenere il percorso del file corrispondente all'ID del canale

        if (filePath == null ) {
            event.reply("Questo canale non è associato a nessun mercato valido.").setEphemeral(true).queue(); // risponde con un messaggio di errore se l'ID non è valido
            return;
        }

        if (fileOption == null) {
            event.reply("Parametro mancante! Inserisci un file JSON valido.").setEphemeral(true).queue();
            return;
        }

        Attachment attachment = fileOption.getAsAttachment();

        if (attachment == null || !attachment.getFileName().endsWith(".json")) {
            event.reply("Parametro mancante! Inserisci un file JSON valido.").setEphemeral(true).queue();
            return;
        }
       
        
      event.deferReply().queue(hook -> {
        synchronized (filePath.intern()) {
            try {
                // Legge il contenuto direttamente dall'URL in RAM via HTTP stream (Zero download su disco)
                URL url = new URI(attachment.getUrl()).toURL(); //ottiene l'url del file JSON caricato come allegato e lo converte in un oggetto URL (URI viene usato per gestire correttamente eventuali caratteri speciali nell'URL)
                
                try (InputStreamReader reader = new InputStreamReader(url.openStream(), StandardCharsets.UTF_8)) {
                    Gson gson = new Gson();
                    
                    // Converte direttamente dallo stream alla lista Java
                    List<merce> nuovaLista = gson.fromJson(reader, new TypeToken<List<merce>>() {}.getType());

                    if (nuovaLista == null || nuovaLista.isEmpty()) {
                        hook.sendMessage("Il file JSON è vuoto o non è valido.").setEphemeral(true).queue();
                        return;
                    }

                    // Aggiorna l'istanza e sovrascrive il file fisso del canale
                    mercato mercatoInstance = new mercato(filePath);
                    mercatoInstance.setLista(nuovaLista);
                    mercatoInstance.salvaLista();

                    hook.sendMessage("Mercato aggiornato con successo leggendo i dati dal file!").queue();
                }

            } catch (Exception e) {
                e.printStackTrace();
                hook.sendMessage("Errore nella lettura del JSON: " + e.getMessage()).setEphemeral(true).queue();
            }
        }
    });
    }
}
