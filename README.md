La base è stata costruita seguendo questa repository https://github.com/Hunter-Boone/discord-bot-java , per poi averci personalmente costruito sopra funzionalità aggiuntive e interazioni diverse.
Questo bot è stato programmato per simulare un ambiente di mercato di merci su discord, per ora non ha un sistema di scambio vero e proprio di monete perché non mi serviva.
Il bot ha vari comandi creati utilizzando l'interfaccia Commands:

Echo->ripete ciò che è stato scritto dall'utente.
Info->Info del bot come messaggio.
Ping->Da il Ping del Gateway.
Mercato->stampa la lista che si trova nel file json correlato al canale (usa id_path).
Acquista->Permette all'utente di acquistare i prodotti da un mercato e aggiorna il file json correlato al canale.
Aggiorna->da la possibilità di fornire un file json su discordo al bot, quest'ultimo modificherà il contenuto del file correlato al canale con quello nuovo.

  BotConfig si occupa della funzione per il bot del token e di caricare il bot inizialmente.
  Il bot del token va inserito su config.properties nella cartella resources.
  CommandListener è la classe che si occupa di fare in modo che il bot riceva i comandi su discord e di caricare la classe Command correlata.
  DiscorbotBot.class è il main, prende il token del bot da config.properties.

  Il mercato utilizza una classe Merce composta da: private String nome, private int quantita, private int costo, private String valuta, insieme alle funzioni correlate per gestirle.
  Mercato è un Arraylist di oggetti merce e per creare una sua istanza bisogna fornire il filepath di un file json raggiungibile, ovviamente insieme a questo costruttore ci sono anche le funzioni
  per gestire la classe mercato.
  id_path è una Hashmap<String,String> in cui il bot accede con l'id del canale dove è stato usato il commando "Mercato" per ricevere il filepath del file json correlato.
