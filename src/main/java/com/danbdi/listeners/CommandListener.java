package com.danbdi.listeners;

import com.danbdi.commands.Command;
import com.danbdi.commands.EchoCommand;
import com.danbdi.commands.InfoCommand;
import com.danbdi.commands.PingCommand;
import com.danbdi.commands.MercatoCommand;
import com.danbdi.commands.AcquistaCommand;
import com.danbdi.commands.AggiornaCommand;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class CommandListener extends ListenerAdapter {
    private static final Logger logger = LoggerFactory.getLogger(CommandListener.class);
    private final Map<String, Command> commands = new HashMap<>(); //mappa per memorizzare i comandi disponibili, 
    // dove la chiave è il nome del comando e il valore è l'oggetto Command corrispondente

    public CommandListener() {
        commands.put("ping", new PingCommand()); //qui vengono registrati i comandi in base all'oggetto command corrispondente
        commands.put("info", new InfoCommand());
        commands.put("echo", new EchoCommand());
        commands.put("mercato", new MercatoCommand());
        commands.put("acquista", new AcquistaCommand());
        commands.put("aggiorna", new AggiornaCommand());
        logger.info("Registered {} commands.", commands.size());
    }

    @Override
    public void onReady(@NotNull ReadyEvent event) {
        logger.info("JDA is ready! Logged in as {}#{}",
                event.getJDA().getSelfUser().getName(),
                event.getJDA().getSelfUser().getDiscriminator());
    }

    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) { //gestisce quando viene chiamato un comando
        String commandName = event.getName();
        Command command = commands.get(commandName);

        if (command != null) {
            logger.debug("Executing slash command: {} from user: {}", commandName, event.getUser().getName());
            command.executeSlash(event);
        } else { //se il comando non è registrato, logga un avviso e risponde all'utente che il comando non è valido
            logger.warn("Unknown slash command: {} from user: {}", commandName, event.getUser().getName());
            event.reply("Unknown command!").setEphemeral(true).queue(); // Ephemeral reply for unknown commands
        }
    }
}
