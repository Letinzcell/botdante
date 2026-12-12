package com.danbdi;

import java.util.EnumSet;

import com.danbdi.config.BotConfig;
import com.danbdi.listeners.CommandListener;
import com.danbdi.mercato.id_path;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiscordBot {
    private static final Logger logger = LoggerFactory.getLogger(DiscordBot.class);
    private static JDA jda;

    public static void main(String[] args) {
         String botToken = BotConfig.getBotToken();

        if (botToken == null || botToken.isEmpty()) {
            logger.error("Bot token not found in config.properties. Please provide a valid token.");
            return; // Exit if no token is found
        }
        new id_path();

        try {
            // Build JDA instance
            jda = JDABuilder.createDefault(botToken)
                    .enableIntents(EnumSet.allOf(GatewayIntent.class)) //cosa possiamo fare
                    .addEventListeners(new CommandListener()) //sente i comandi dal server Discord e li gestisce tramite la classe CommandListener
                    .build();

            jda.awaitReady();
            logger.info("Bot is online and ready!");

            registerSlashCommands(); 
        } catch (Exception e) {
            logger.error("Error starting the bot: ", e);
        }
    }

    private static void registerSlashCommands() { //registra i comandi slash del bot, che sono comandi che gli utenti possono digitare direttamente nella chat di Discord
        if (jda == null) {
            logger.error("JDA instance is not initialized. Cannot register slash commands.");
            return;
        }

        logger.info("Registering Slash Commands...");
        jda.updateCommands() //aggiorna i comandi slash del bot, cioè li registra sul server Discord
                .addCommands( //aggiunge i comandi slash al bot
                        Commands.slash("ping", "Verifica la latenza del bot verso il gateway di Discord."),
                        Commands.slash("info", "Fornisce le informazioni sul bot."),
                        Commands.slash("echo", "Risponde con il tuo messaggio")
                                .addOption(OptionType.STRING, "text", "Il testo da ripetere", true),
                        Commands.slash("mercato", "Stampa i prodotti del mercato corrispondente al canale in cui si usa"),
                        Commands.slash("acquista", "Acquista un prodotto dal mercato")
                                .addOption(OptionType.STRING, "nome", "Il nome del prodotto da acquistare", true)
                                .addOption(OptionType.INTEGER, "quantita", "La quantità del prodotto da acquistare", true),
                            Commands.slash("aggiorna", "Aggiorna il mercato con un nuovo file JSON")
                                .addOption(OptionType.ATTACHMENT, "file_json", "Il file JSON da caricare", true))               
                .queue(success -> logger.info("Slash commands registered successfully!"),
                        failure -> logger.error("Failed to register slash commands: ", failure));
    }
    
}
