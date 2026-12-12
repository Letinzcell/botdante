package com.danbdi.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;

import com.danbdi.mercato.*;

public class AcquistaCommand implements Command {
    @Override
    public String getName() {
        return "acquista";
    }

    @Override
    public String getDescription() {
        return "Acquista un prodotto dal mercato";
    }

    @Override
    public void executeSlash(SlashCommandInteractionEvent event) {
        OptionMapping Nome = event.getOption("nome");
        OptionMapping Quantita = event.getOption("quantita");
        String id = event.getChannel().getId(); // Prendo l'ID del canale in cui è stato eseguito il comando
        String filePath = id_path.getPathById(id); // Usa id_path per ottenere il percorso del file corrispondente all'ID del canale

        if (filePath == null ) {
            event.reply("Questo canale non è associato a nessun mercato valido.").setEphemeral(true).queue(); // risponde con un messaggio di errore se l'ID non è valido
        }

        if (Nome == null || Quantita == null) {
        event.reply("Parametri mancanti! Inserisci nome e quantità.").setEphemeral(true).queue();
        return;
    }

    // 3. Differiamo la risposta
    event.deferReply().queue(hook -> {
        synchronized (filePath.intern()) {
            mercato mercatoInstance = new mercato(filePath);

            if (mercatoInstance.getLista().isEmpty()) {
                hook.sendMessage("Il mercato è vuoto, non ci sono prodotti da acquistare!").setEphemeral(true).queue();
            } else {
                String nomeProdotto = Nome.getAsString();
                int quantitaProdotto = Quantita.getAsInt();

                String risultato = mercatoInstance.acquistaProdotto(nomeProdotto, quantitaProdotto);
                hook.sendMessage(risultato).queue();
            }
        }
    });
}
}
