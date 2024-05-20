# **Report Tecnico**

# **Introduzione**

In questa relazione tecnica verranno presentati i dettagli relativi al progetto Ataxx, focalizzandosi sul modello di dominio, i requisiti specifici, il manuale utente e un'analisi retrospettiva.

# **Modello di Dominio**

Il modello di dominio descrive le entità e le relazioni all'interno del sistema. Ecco una rappresentazione visuale:

![modello](./img/dominio1.png) 

Comprende le seguenti Entità:

* Tavoliere: rappresenta il tabellone di gioco.
* Pedina: rappresenta una pedina del gioco, è parte di tavoliere.
* Giocatore: rappresenta un partecipante al gioco, controlla una pedina per turno.
* Mossa: rappresenta una mossa che una pedina può effettuare durante il gioco.
* Duplicazione: rappresenta una tipologia di mossa in cui una pedina si duplica su una casella  adiacente.
* Salto: rappresenta una tipologia di mossa in cui una pedina salta su una casella adiacente.

Le relazioni all’interno del modello sono le seguenti:
* Il giocatore controlla la pedina.
* Il giocatore può decidere di abbandonare o uscire dalla partita.
* Due giocatori giocano una partita.
* La pedina è parte di giocatore e viene controllata da giocatore.
* Il tavoliere è composto da 0 o più pedine 
* Una mossa può essere di due tipologie, duplicazione o salto.
* La partita è composta da tavoliere 

# **Requisiti Specifici**

# ***Requisiti funzionali***
I requisiti funzionali delineano le funzionalità specifiche che il sistema deve fornire agli utenti. Queste includono:

-RF1: Il sistema al comando /help o invocando il sistema con flag - -help o -h deve dare una descrizione concisa dei comandi disponibili, uno per riga. Ad esempio :
* gioca
* esci
* ….

-RF2: Il sistema al comando /gioca, se nessuna partita è in corso, mostra il tavoliere con le pedine in posizione iniziale e si predispone a ricevere la prima mossa di gioco del nero o altri comandi.

-RF3: Il sistema al comando /vuoto deve mostrare il tavoliere vuoto di 49 caselle quadrate ( 7 per lato) con le righe numerate da 1 a 7 e le colonne numerate da ‘a’ a ‘g’.

-RF4: Il sistema al comando /tavoliere deve garantire due opzioni, la prima: se il gioco non è iniziato l’app o il sistema deve suggerire il comando gioca. La seconda: se il gioco è iniziato, l’app mostra la posizione di tutte le pedine sul tavoliere; le pedine sono mostrare in formato Unicode.

-RF5: Il sistema al comando /qualimosse se il gioco non è iniziato il sistema deve suggerire all’utente il comando gioca, mentre se il gioco è iniziato il sistema deve mostrare quali mosse sono disponibili per il gioco di turno, evidenziando: 
•   In giallo le caselle raggiungibili con mosse che generano una nuova pedina.
•   In arancione le caselle raggiungibili eseguendo un salto.
•   In rosa le caselle raggiungibili con le due mosse precedentemente descritte.

-RF6: Il sistema al comando /abbandona chiede conferma, se la conferma è positiva, il sistema o l’app comunica che il bianco o il nero ha vinto per abbandono e dichiara per x a 0 dove x è il numero di pedine rimaste all’avversario. Se la conferma è invece negativa, allora l’app o il sistema si predispone a ricevere nuovi tentativi o comandi. 

-RF7: Il sistema al comando /esci chiede conferma, se la conferma è positiva, l’app o il sistema si chiude, restituendo il controllo al sistema operativo. Se la conferma è negativa, l’app si predispone a ricevere nuovi tentativi o comandi. 

# ***Requisiti non funzionali***
I requisiti non funzionali definiscono le proprietà del sistema, come la affidabilità, efficienza, usabilità, manutenibilità, portabilità.
Tra i requisiti non funzionali troviamo: 

-RF1: Il container docker dell’app o del sistema deve essere eseguito da terminali che supportano Unicode con encoding UTF-8 o UTF-16.
Elenco dei terminali supportati 

Linux:
* terminal

Windows:
* Powershell 
* Git Bash (in questo caso il comando Docker ha come prefisso winpty; es: winpty docker -it …)

# **Manuale Utente**
Il manuale utente fornisce istruzioni dettagliate su come utilizzare il sistema. Ecco di seguito i comandi disponibili con i corrispondenti risultati.

I comandi disponibili:

Appena si avvia il gioco, il sistema ti chiedere di digitare il comando /help per vedere i comandi

![inizio](./img/inizio.jpeg)
* /help: Mostra l’help con l’elenco dei comandi disponibili

![help](./img/help.jpeg)
* /gioca: inizia una nuova partita

![gioca](./img/gioca.jpeg) 
* /vuoto: mostra il tavoliere vuoto con la numerazione delle tabelle

![vuoto](./img/vuoto.jpeg)
* /tavoliere: mostra il tavoliere con le pedine e la numerazione, come precondizione deve essere avviata una partita con /gioca

![tavoliere](./img/tavoliere.jpeg)
* /qualimosse: Visualizza le mosse possibili di una pedina

![qualimosse](./img/qualimosse.jpg)
* /abbandona: Abbandona la partita in corso

![abbandona](./img/abbandona.jpeg)

Se l’utente digita “s” si abbandona la partita, se digita “n”, si ritorna nella partita.
* /esci: Chiude il gioco

![esci](./img/esci.jpeg)

Se l’utente digita “s” il gioco si chiude, se digita “n”, si ritorna nel gioco.

# **Analisi Retrospettiva**
In questa sezione verrà esaminata l’analisi retrospettiva dello sviluppo del progetto. I dettagli relativi agli Sprint, in particolare:

# *Sprint 0*
Nell’Sprint 0 è stata condotta un’analisi retrospettiva utilizzando il modello “Arrabbiato, Triste, Felice”. Di seguito è riportato un riepilogo: 


![retrospettiva](./img/retrospettiva.png)


 

