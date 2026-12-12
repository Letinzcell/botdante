package com.danbdi.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public interface Command {
    String getName();

    String getDescription();

    void executeSlash(SlashCommandInteractionEvent event);
}

//questa è un interfaccia importata in ogni commando per poi fare ovveride dei metodi per comando