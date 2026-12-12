package com.danbdi.commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.awt.Color;

public class InfoCommand implements Command {

    @Override
    public String getName() {
        return "info";
    }

    @Override
    public String getDescription() {
        return "Displays information about the bot.";
    }

    @Override
    public void executeSlash(SlashCommandInteractionEvent event) { //creo un embed con le informazioni del bot e lo invio come risposta al comando slash
        EmbedBuilder embedBuilder = new EmbedBuilder();
        embedBuilder.setTitle("INFO");
        embedBuilder.setDescription("Questo è Dante il mercante, un bot creato per portare i mercati del GRV online. Ogni suo comando / ha una funzione specifica spiegata quando lo si richiama su discord.");
        embedBuilder.setColor(new Color(148, 0, 211));
        embedBuilder.addField("Autore", "Letinz", false);
        embedBuilder.addField("Linguaggio", "Java", true);
        embedBuilder.addField("Libreria", "JDA (Java Discord API)", true);
        embedBuilder.setFooter("Created with ❤️");

        MessageEmbed embed = embedBuilder.build();
        event.replyEmbeds(embed).queue();

    }
}