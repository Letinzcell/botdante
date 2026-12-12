package com.danbdi.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import com.danbdi.mercato.*;

public class MercatoCommand implements Command {

    @Override
    public String getName() {
        return "mercato";
    }

    @Override
    public String getDescription() {
        return "Stampa i prodotti del mercato corrispondente al canale in cui si usa";
    }

    @Override
    public void executeSlash(SlashCommandInteractionEvent event) {
        String id = event.getChannel().getId(); // Prendo l'ID del canale in cui è stato eseguito il comando
        String filePath = id_path.getPathById(id); // Usa id_path per ottenere il percorso del file corrispondente all'ID del canale

        if (filePath == null ) {
            event.reply("Questo canale non è associato a nessun mercato valido.").setEphemeral(true).queue(); // risponde con un messaggio di errore se l'ID non è valido
            return;
        }
        event.deferReply().queue(hook -> {
            synchronized (filePath.intern()) {
            mercato mercatoInstance = new mercato(filePath);

                 if (mercatoInstance.getLista().isEmpty()) {
                // Usiamo hook.sendMessage (o setEphemeral tramite InteractionHook se necessario)
                 hook.sendMessage("Il mercato è vuoto, tornate la prossima settimana!").setEphemeral(true).queue();
                 } else {
                 hook.sendMessage(mercatoInstance.toString()).queue();
                }
            }
        });
    }
}

