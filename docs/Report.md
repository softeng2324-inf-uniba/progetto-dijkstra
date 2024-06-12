# **Report Tecnico**

## Indice 
- [1. Introduzione](#1-introduzione)
- [2. Modello Di Dominio](#2-modello-di-dominio)
- [3. Requisiti specifici](#3-requisiti-specifici)
  - [3.1 Requisiti Funzionali](#31-requisiti-funzionali)
  - [3.2 Requisiti non Funzionali](#32-requisiti-non-funzionali)
- [4. System Design](#4-system-design)
  - [4.1 Diagramma dei Package](#41-diagramma-dei-package)
  - [4.2 Diagramma delle componenti](#42-diagramma-delle-componenti)
  - [4.3 Architettura dell'applicazione](#43-architettura-dellapplicazione)
  - [4.4 Commenti sulle decisioni prese](#44-commenti-sulle-decisioni-prese)
- [5. OO Design](#5-oo-design)
  - [5.1 Diagramma delle classi e di sequenza](#51-diagramma-delle-classi-e-di-sequenza)
  - [5.2 Principi di OO Design](#52-principi-di-oo-design)
    - [5.2.1 Principi Solid](#521-principi-solid)
  - [5.3 Design Pattern](#53-design-pattern)
  - [5.4 Commenti sulle decisioni prese](#54-commenti-sulle-decisioni-prese)
- [6. Riepilogo dei Test](#6-riepilogo-del-test)
  - [6.1 Strumenti di anlisi/testing del codice utilizzati](#61-strumenti-di-anlisitesting-del-codice-utilizzati)
  - [6.2 Presentazione esiti test e considerazioni](#62-presentazione-esiti-test-e-considerazioni)
  - [6.3 Descizione dei test effettuati](#63-descizione-dei-test-effettuati)
- [7. Manuale utente](#7-manuale-utente)
- [8. Processo di sviluppo e organizzazione del lavoro](#8-processo-di-sviluppo-e-organizzazione-del-lavoro)
  - [8.1 Introduzione al processo di sviluppo](#81-introduzione-al-processo-di-sviluppo)
  - [8.2 Roadmap degli sprint](#82-roadmap-degli-sprint)
  - [8.3 Gestione degli sprint](#83-gestione-degli-sprint)
    - [Sprint  0](#sprint--0)
    - [Sprint 1](#sprint-1)
    - [Sprint 2](#sprint-2)
  - [8.4 Software utilizzati](#84-software-utilizzati)
  - [8.5 Comunicazione interna al team](#85-comunicazione-interna-al-team)
- [9. Analisi retrospettiva](#9-analisi-retrospettiva)
  - [9.1 **Sprint 0**:](#91-sprint-0)
  - [9.2 **Sprint 1**:](#92-sprint-1)
  - [Problemi identificati e Azioni correttive](#problemi-identificati-e-azioni-correttive)
# 1. Introduzione


In questa relazione tecnica verranno presentati i dettagli relativi al progetto Ataxx, focalizzandosi sul modello di dominio, i requisiti specifici, il manuale utente e un'analisi retrospettiva.

# 2. Modello Di Dominio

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

# 3. Requisiti specifici


## 3.1 Requisiti Funzionali

I requisiti funzionali delineano le funzionalità specifiche che il sistema deve fornire agli utenti. Queste includono:

*-[**RF1**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/15): Il sistema al comando /help o invocando il sistema con flag -help o -h deve dare una descrizione concisa dei comandi disponibili, uno per riga. Ad esempio :*
* gioca
* esci
* ….

*-[**RF2**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/16): Il sistema al comando /gioca, se nessuna partita è in corso, mostra il tavoliere con le pedine in posizione iniziale e si predispone a ricevere la prima mossa di gioco del nero o altri comandi.*

*-[**RF3**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/17): Il sistema al comando /vuoto deve mostrare il tavoliere vuoto di 49 caselle quadrate ( 7 per lato) con le righe numerate da 1 a 7 e le colonne numerate da ‘a’ a ‘g’.*

*-[**RF4**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/18): Il sistema al comando /tavoliere deve garantire due opzioni, la prima: se il gioco non è iniziato l’app o il sistema deve suggerire il comando gioca. La seconda: se il gioco è iniziato, l’app mostra la posizione di tutte le pedine sul tavoliere; le pedine sono mostrare in formato Unicode.*

*-[**RF5**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/19): Il sistema al comando /qualimosse se il gioco non è iniziato il sistema deve suggerire all’utente il comando gioca, mentre se il gioco è iniziato il sistema deve mostrare quali mosse sono disponibili per il gioco di turno, evidenziando:*

•   In giallo le caselle raggiungibili con mosse che generano una nuova pedina.

•   In arancione le caselle raggiungibili eseguendo un salto.

•   In rosa le caselle raggiungibili con le due mosse precedentemente descritte.

*-[**RF6**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/20): Il sistema al comando /abbandona chiede conferma, se la conferma è positiva, il sistema o l’app comunica che il bianco o il nero ha vinto per abbandono e dichiara per x a 0 dove x è il numero di pedine rimaste all’avversario. Se la conferma è invece negativa, allora l’app o il sistema si predispone a ricevere nuovi tentativi o comandi.* 

*-[**RF7**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/21): Il sistema al comando /esci chiede conferma, se la conferma è positiva, l’app o il sistema si chiude, restituendo il controllo al sistema operativo. Se la conferma è negativa, l’app si predispone a ricevere nuovi tentativi o comandi.*

*-[**RF8**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/43): Il sistema permette al giocatore di giocare una nuova pedina in una casella adiacente a una propria pedina. In particolare a partita in corso, l'applicazione deve accettare che il giocatore di turno giochi sul tavoliere una nuova pedina , bianca o nera, in una casella adiacente sia in senso ortogonale che in diagonale, ad un'altra in cui vi sia già una propria pedina, utilizzando una notazione algebrica del tipo: **a1-a2**, dove a1 è la casella di partenza e a2 è la casellla adicente.*

*-[**RF9**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/44): Il sistema permette al giocatore di spostare una propria pedina saltando una casella adiacente. In particolare a partita in corso il gioco deve accettare che il giocatore di turno sposti sul tavoliere una propria pedina, con il saltto di una casella adiacente, utilizzando una notazione algebrica del tipo: **a1-a3**, dove a1 è la casella di partenza e a3 è la casella di arrivo.*

  - La casella di arrivo deve essere libera e non deve essere adiacente alla casella originaria.
  - La casella saltata può anche essere occupata da una propria pedina o da una pedina avversaria.

*-[**RF10**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/45): Il sistema deve permette al giocatore di catturare una pedina avversaria come effetto di una mossa. Se al termine di una mossa vi sono pedina avversarie adiacenti alla casella di arrivo, sia per la mossa di espansione che di spostamento, queste vengono catturate cambiando di colore.*

*-[**RF11**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/46):Il sistema al comando /mosse mostra la storia delle mosse con notazione algebrica, ad esempio:*
   1. a1-a2(N); 2. g7-g6(B;)

*-[**RF12**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/47): Il sistema fa passare il turno per impossibilità di movimento. In particolare se il giocatore non può muovere nessuna pedina del proprio colore, l'app avvisa che il turno passa all'altro colore.*

*-[**RF13**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/48): Il sistema fa visualizzare alla fine della partita il vincitore con i propri punti. In particolare se nessuna pedina può essere mossa perchè le casella del tavoliere sono state tutte riempite, allora l'app dichiare il vincitore, bianco o nero, e riporta i punti del Bianco e Nero contando le rispettive pedine.
Poi il sistema si predispone a ricevere nuovi comandi.*

*-[**RF14**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/49):Il sistema al comando /tempo mostra il tempo trascorso dall'inizio partita nel formato ore:minuti:secondi.*

*-[**RF15**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/50): Il sistema al comando /blocca xn, dove `xn`sono le coordinate di una casella, la casella xn non è accessibile per le pedine ed è mostrata sul tavoliere con uno sfondo grigio.*

Non è possibile bloccare:
  - le caselle di partenza del gioco
  - tutte le caselle adiacenti a una casella di partenzaa del gioco, rendendo impossibile la mossa di espansione di una pedina a inizio gioco.
  - tutte le casella a distanza 2 da una casella di partenza del gioco, rendendo impossibile la mossa di salto di una pedina a inizio gioco.

  Non È possibile bloccare più di 9 caselle.





## 3.2 Requisiti non Funzionali

I requisiti non funzionali definiscono le proprietà del sistema, come la affidabilità, efficienza, usabilità, manutenibilità, portabilità.
Tra i requisiti non funzionali troviamo: 

- ***RNF1***: Il container docker dell’app o del sistema deve essere eseguito da terminali che supportano Unicode con encoding UTF-8 o UTF-16.
Elenco dei terminali supportati 

Linux:
* terminal

Windows:
* Powershell 
* Git Bash (in questo caso il comando Docker ha come prefisso winpty; es: winpty docker -it …)


# 4. System Design

## 4.1 Diagramma dei Package
![Diagrammadeipackage.png](./img/Diagrammadeipackage.png)

La suddivisione in package è stata effettuata raggruppando le classi in base alle loro responsabilità e ai compiti che svolgono. È stato adottato il pattern architetturale Entity Control Boundary (ECB), che suddivide le classi in tre categorie principali:

- **CONTROL**: Queste classi gestiscono la logica dell'applicazione. Coordinano le interazioni tra le entità e processano le richieste dei giocatori, assicurando che il comportamento del sistema sia corretto e coerente.

- **BOUNDARY**: Queste classi fungono da interfaccia tra l'utente e il sistema. Sono responsabili della gestione dell'interazione con l'utente, ricevendo i comandi e mostrando i risultati delle operazioni, curando quindi la logica di presentazione.

- **ENTITY**: Queste classi rappresentano le entità del dominio applicativo. Modellano i concetti fondamentali del dominio del problema, gestendo le informazioni e le interazioni inerenti alle entità del gioco.

Questa suddivisione aiuta a mantenere il codice organizzato, facilitando la manutenzione e l'evoluzione del sistema.

## 4.2 Diagramma delle componenti

![diagrammacomponenti](./img/diagrammacomponenti.png)

## 4.3 Architettura dell'applicazione

l package **control** contiene la classe **App**, che è responsabile dell'inizializzazione e dell'avvio del software.

Il package application_package contiene i subpackage entity e boundary.

**Package entity**

Il package entity include le seguenti classi:

- **Partita**: Gestisce tutte le funzionalità relative alla partita.
- **Coordinate**: Rappresenta le coordinate utilizzate nel gioco.
- **Giocatore**: Astrazione del giocatore, contenente informazioni e comportamenti associati.
- **Tempo**: Gestisce il trascorrere del tempo durante la partita.
- **Tavoliere**: Rappresenta il campo di gioco.
- **Mossa**: Classe astratta che rappresenta una mossa nel gioco.
- **Salto**: Classe specializzata che eredita da Mossa, rappresentando una mossa di salto.
- **Duplicazione**: Classe specializzata che eredita da Mossa, rappresentando una mossa di duplicazione.

**Package boundary**

Il package boundary include:

- **Screen**: Gestisce l'interfaccia con l'utente, ricevendo comandi e mostrando i risultati delle operazioni.
Questa struttura organizza le classi in base alle loro responsabilità e ruoli nel sistema, facilitando la manutenzione e l'espansione del software.

## 4.4 Commenti sulle decisioni prese
Il team di sviluppo ha optato per il pattern architteturale ECB (Entity-Contrl-Boundary) per la sua semplicità ed efficacia. Questo pattern è stato scelto principalmente per due motivi
  1. Separazione delle Responsabilitá: ECB suddivide le classi in base alle loro specifiche responsabilità, garantendo una chiara distinzione tra entità, logica di controllo e interfacce utente. Questo approccio è in linea con i principi della programmazione orientata agli oggetti (OO Deign), favorendo una progettazione pulita e coerente.
  2. Manutenibilità e Testabilità: La modularitá delle componenti che caratterizza il pattern ECB rende il codice più facile da mantenere e testare. La separazione delle preoccupazioni permette di isolare e verificare singolarmente ogni parte del sistema, migliorando l'affidabilitá e la qualità del software sviluppato.

# 5. OO Design

## 5.1 Diagramma delle classi e di sequenza

Qui sono riportati i diagrammi delle classi e sequenza delle user story più importanti.

-[***RF2***](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/16) Il sistema al comando /gioca, se nessuna partita è in corso, mostra il tavoliere con le pedine in posizione iniziale e si predispone a ricevere la prima mossa di gioco del nero o altri comandi.

- **Diagramma delle classi** 
- ![DiagrammaClassiGioca](./img/DiagrammaClassiGioca.png)

- **Diagramma di sequenza**
 ![sequenzaGioca](./img/sequenzaGioca.png)

-[**RF6**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/20): Il sistema al comando /abbandona chiede conferma, se la conferma è positiva, il sistema o l’app comunica che il bianco o il nero ha vinto per abbandono e dichiara per x a 0 dove x è il numero di pedine rimaste all’avversario. Se la conferma è invece negativa, allora l’app o il sistema si predispone a ricevere nuovi tentativi o comandi.

- **Diagramma delle Classi**
![abbandonaC](./img/abbandonaC.png)

 - **Diagramma di sequenza**
 ![sequenzaAbbandona](./img/sequenzaAbbandona.png)

-[**RF10**](https://github.com/softeng2324-inf-uniba/progetto-dijkstra/issues/45):Il sistema deve permette al giocatore di catturare una pedina avversaria come effetto di una mossa. Se al termine di una mossa vi sono pedina avversarie adiacenti alla casella di arrivo, sia per la mossa di espansione che di spostamento, queste vengono catturate cambiando di colore.

- **Diagramma delle Classi**
![catturaC](./img/catturaC.png)


- **Diagramma di sequenza**
![sequenzaCattura](./img/sequenzaCattura.png)

## 5.2 Principi di OO Design
Poiché il progetto è stato sviluppato in Java, un linguaggio intrinsecamente orientato agli oggetti, l'architettura dell'applicazione doveva seguire i seguenti principi:

-**Information Hiding** :

Gli attributi di tutte le classi sono privati e sono stati resi accessibili tramite metodi getter e setter per garantire un accesso controllato e corretto. Quando un metodo utilizza un altro metodo di servizio, quest'ultimo è stato reso privato.

-**Alta coesione** :

Le classi hanno una responsabilità ben definita, grazie all'adozione della tassonomia ECB e dei pattern di design utilizzati.

-**Basso accoppiamento** :

Seguendo il principio dell'incapsulamento delle informazioni, il progetto evita dipendenze forti tra i componenti, riducendo la propagazione delle modifiche.

-**Separazione della presentazione** :

Grazie all'uso della tassonomia ECB, le classi Boundary gestiscono esclusivamente la logica di presentazione e l'interazione con l'utente, mentre le classi Control implementano la logica di dominio.

-**Non ripetersi (DRY)** :
Il principio DRY è stato rispettato, in quanto non ci sono duplicazioni di codice all'interno del progetto, e dove possibile si è sfruttata l'esistenza di classi esistenti o metodi già implementati per realizzare la logica dell'applicazione.

### 5.2.1 Principi Solid
I principi SOLID sono intesi come linee guida per lo sviluppo di software leggibile, estendibile e manutenibile:

- Single Responsibility: ogni classe ha una sola responsabilità.

- Open-Closed: le classi sono aperte all'estensione e chiuse alle modifiche mediante i modificatori di accesso giusti e alla modularità fornita dall'architettura

- Liskov Substitution: le classi che implementano delle mosse sono le uniche che estendono un'altra classe, e vengono utilizzate al posto del padre correttamente, essendo vitali per il funzionamento dell'intera applicazione. Vedi ad esempio (duplicazione e salto).

- Interface Segregation: non sono state utilizzate interfacce

- Dependency Inversion: Le classi ad alto livello non dipendono dalle classi a bassi livello.

## 5.3 Design Pattern

Come design pattern abbiamo utilizzato il `design pattern decorator`, in particolare abbiamo utilizzato all'interno della classe astratta Mossa. In tal modo siamo riusciti a specializzare i vari tipi di Mossa, come Duplicazione e Salto. Il sistema in tal modo è stato reso estendibile qualora in futuro si vuole aggiungere una nuova mossa, sarà sufficiente estendere la classe Mossa.

## 5.4 Commenti sulle decisioni prese

Abbiamo deliberatamente optato per una progettazione quanto più semplice possibile, che consentisse tuttavia uno sviluppo asincrono delle diverse componenti. Questo approccio mirava a ottimizzare i tempi e a coinvolgere l'intero gruppo di lavoro. Sebbene tale scelta abbia iniziato a mostrare i propri limiti nella fase finale. Quando il numero di comandi è aumentato considerevolmente, ci ha comunque permesso di consegnare un'applicazione completa e funzionante.


# 6. Riepilogo del test
## 6.1 Strumenti di anlisi/testing del codice utilizzati
- [JUnit 5](https://junit.org/junit5/)
- [Checkstyle](https://checkstyle.sourceforge.io)
- [Spotbugs](https://spotbugs.github.io)
- [PMD](https://pmd.github.io)

## 6.2 Presentazione esiti test e considerazioni

Nello Sprint 2, il team Dijkstra ha lavorato su Verification&Validation (V&V), suddividendola in due fasi: una statica e una dinamica. La fase statia ha coinvolto l'analisi del codice mediante Checkstyle, Spotbugs e PMD. La fase dinamica si è concentrata sulla generazione di casi di test con JUnit 5 e sulla verifica dell'operatività dei metodi.

Di seguito si possono notare gli esiti delle fasi di test.

- Esito test JUnit 5:

![TestSummary](./img/TestSummary.jpeg)

- Esito CheckStyle Main:

![checkstylemain](./img/checkstylemain.jpeg)

- Esito CheckStyle Test:

![checkstyletest](./img/checkstyletest.jpeg)

- Esito PMD Main :

![PMD.main.](./img/PMD.main.jpeg)

- Esito PMD Test :

![PMDTest](./img/PMDTest.jpeg)

- Esito Spotbugs Main :

![SpotBugsMain](./img/SpotBugsMain.jpeg)

- Esito Spotbugs Test:

![SpotBugsTest](./img/SpotBugsTest.jpeg)


## 6.3 Descizione dei test effettuati 
È stata redatta una classe di test per ogni classe del software a eccezione delle classi Boundary e quelle private, in quanto è stato applicato il principio di presentazione separata. Tutte le classi di test sono state raggruppate in un unico package denominato "test" separato dal resto del codice e la struttura delle classi nel package test rispecchia la struttura delle classi nel package main. Inoltre tutti i metodi di test hanno la stringa "Test" come sufisso in testa al nome del metodo.

Per favorire la metodologia dello sviluppo agile abbiamo testato singolarmente ogni metodo public di ogni classe. In modo da garantirne il corretto funzionamento. Anche in caso limite.

# 7. Manuale utente
Il manuale utente fornisce istruzioni dettagliate su come utilizzare il sistema. Ecco di seguito i comandi disponibili con i corrispondenti risultati.

I comandi disponibili:

Appena si avvia il gioco, il sistema ti chiedere di digitare il comando /help per vedere i comandi

![inizio](./img/inizio.jpeg)
* /help: Mostra l’help con l’elenco dei comandi disponibili

![help](./img/help.jpeg)
* /gioca: inizia una nuova partita, per muoversi nel tavoliere bisogna inserire come primo parametro la casella della pedina che si vuole spostare e come secondo paramtro la casella in cui spostare la pedina. Questo comando va inserito nella forma a1-b1. 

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

* /mosse , mostra lo storico delle mosse effettuate. Ovviamente una volta avviata la partita. 

![mosse](./img/mosse.jpeg)

* /blocca `xn`, dove `xn` è la coordinata del tavoliere da blocccare. Questo si fa prima di fare il comando /gioca

![blocca](./img/blocca.jpeg)

![blocca1](./img/blocca1.jpeg)

* /sblocca , mi sblocca tutte le caselle che ho bloccato.

![sblocca](./img/sblocca.jpeg)


* /tempo: l'app mostra il tempo trascorso dall’inizio partita nel formato ore:minuti:secondi.

![tempo](./img/tempo.jpeg)

* /esci: Chiude il gioco

![esci](./img/esci.jpeg)



Se l’utente digita “s” il gioco si chiude, se digita “n”, si ritorna nel gioco.

# 8. Processo di sviluppo e organizzazione del lavoro
## 8.1 Introduzione al processo di sviluppo
Durante l'intero periodo di sviluppo del progetto, il gruppo ha impiegato la metodologia *Agile*. Questo metodo prevede una fase iniziale di analisi dei requisiti seguita da continui miglioramenti e aggiornamenti del software, effettuati dai membri del team di sviluppo.

Il processo di sviluppo è stato strutturato seguendo un approccio **simil-scrum**. La metodologia Scrum offre delle iterazioni time-boxed, dette anche **Sprint**. In questo modo si è potuto suddividere l'intero sviluppo del progetto in 3 Sprint, ciascuno dei quali avente durata di 2 settimane.

Il professore ha ricoperto il ruolo di **Product Owner**. Durante ogni Sprint, sia in aula che tramite Microsoft Teams, ha comunicato i requisiti sotto forma di *Definition of Done e User Story*. Il team ha creato una board per ciascun Sprint e, a partire dallo Sprint 1, ha sviluppato il Product Backlog per raccogliere le User Story degli Sprint futuri.

È stata definita un'organizzazione in stile Kanban per una Board avente 5 sezioni:
* **To Do**: Task da risolvere;
* **In Progress**: Task prese in carico dall'assignee;
* **Review**: Task risolte, in fase di revisione;
* **Ready**: Task risolte e revisioate dai reviewers;
* **Done**: Task risolte, revisionate dai reviewers e approvate dal *Product Owner*.

La Board è stata gestita utilizzando la sezione Project messa a disposizione da Github. Tale organizzazione, per la gestione dei task, è stata impostata per i vari Sprint in modo tale da dividere il lavoro e tracciare i progressi dei vari task.

Per gestire lo sviluppo dei task è stato adottato il Github Flow. Ogni issue, identificata progressivamente con `#n`, ha portato alla creazione di un branch specifico, denominato `issue#n`, da parte del membro del team a cui è stata assegnata. Al termine del lavoro, il membro sottoponeva il risultato a un minimo di un revisore attraverso una **Pull Request**, dove si discutevano eventuali problemi e possibili miglioramenti per completare l'issue. Una volta approvata la Pull Request, il branch associato veniva unito al branch principale e successivamente cancellato.

Ogni Sprint del progetto è stato associato a una **Milestone** e a un **Project specifico**. All'interno di ciascun Project sono state incluse le issue da completare per lo Sprint corrente. Questo approccio ha permesso di ottenere una visione d'insieme dei task e dei progressi del team, mantenendo traccia delle issue da avviare, di quelle in corso, in fase di revisione e pronte per la valutazione del *Product Owner*.

Ogni volta che un'issue veniva completata, i progressi della **Milestone** venivano aggiornati. Il completamento di una Milestone indicava che tutte le issue assegnate per lo Sprint corrente erano state risolte.


## 8.2 Roadmap degli sprint

| Sprint N. | Descrizione                                                    | Data Inizio | Data Fine | Durata   | Data Feedback    |
|-----------|----------------------------------------------------------------|-------------|-----------|----------|------------------|
| 0         | Dimostrare familiarità con Git, GitHubFlow e il processo agile | 31/3/2024   | 12/4/2024 | 13 giorni| 15-19 aprile     |
| 1         | Preparare il gioco                                             | 6-7/5/2024  | 21/5/2024 | 15 giorni| 30-31 maggio     |
| 2         | Completare il gioco, assicurando la qualità                    | 29/5/2024   | 12/6/2024 | 14 giorni| 13-27 giugno     |


## 8.3 Gestione degli sprint
Dato l'utilizzo del framework Scrum, gli Sprint si compongono di quattro fasi principali: analisi, progettazione, implementazione e testing.
### Sprint  0
L'obbiettivo dello *Sprint* era quello di mostrare familiarità con Git, Github e il processo Agile.

* In questo Sprint, i task riguardavano principalmente la documentazione, consentendo al team di familiarizzare con gli strumenti e i processi senza complicazioni dovute all'analisi, progettazione e stesura di codice. Pertanto, la fase di progettazione non è stata inclusa.

* La fase di implementazione ha previsto la stesura del codice di condotta per definire convenzioni interne, la modifica della Guida per lo studente.md e del README.md, e la creazione di un file contenente la biografia dell'ispiratore del gruppo.

* La fase di testing ha previsto la revisione dei documenti per correggere eventuali errori sfuggiti nelle Review e apportare migliorie alla repository, come la correzione della struttura del README o l'eliminazione delle immagini inutilizzate dalla Guida per lo Studente.md.

### Sprint 1

L'obbiettivo dello *Sprint* era preparare il gioco.

* Durante la fase di analisi, è stato convocato uno Scrum Meeting per leggere e assegnare i task più impegnativi, al fine di garantire una distribuzione equa del carico di lavoro in base alle conoscenze di ciascun componente. La User Story più complessa, riguardante la visualizzazione delle mosse possibili, è stata assegnata a due membri del team poichè essi avevano maggiore esperienza in Java.

* Nella fase di progettazione, è stato sviluppato il modello di dominio con una prospettiva concettuale. Questa fase ha richiesto una comunicazione continua tra il responsabile della progettazione e i revisori, poiché il modello fornisce una visione complessiva del progetto.

* Nella **fase di implementazione**, ogni assegnatario ha lavorato individualmente, coordinandosi con gli altri membri del team per minimizzare eventuali **Merge Conflicts**.

Durante la **fase di testing**, i componenti coinvolti (assegnatari e revisori) hanno utilizzato sia metodologie sincrone che asincrone. È stato utilizzato un server discord/whatsapp oppure gli strumenti delle Pull Request di Github.

### Sprint 2

L'obbiettivo dello *Sprint* era quello di completare il gioco, assicurando la qualità.

* Durante la fase di analisi, è stato convocato uno Scrum Meeting per discutere e per assegnare i vari task del gruppo di lavoro. Prima di iniziare le nuove task dello Sprint 2 abbiamo risolto gli errori che sono stati riportati nello Sprint 1 nel giorno del feedback.
Nel nostro caso , la mancanza dell'indice nel report.md.

* Nella fase di progettazione sono stati sviluppati il diagramma dei package, relativo al System Design, insieme ai diagrammi delle classi e i dragrammi di sequenza delle user story principali, ovvero:
    * /gioca, inizi una nuova partita
    * /abbandona, abbandoni la partita avviata.
    * Effettuare una cattura, in cui "catturi" la pedina dell'avversaio

* Nella fase implementativa ogni assegnatario ha continuato a lavorare individualmente alla propria user story, ovviamente mantenendosi in contatto con gli altri membri del team. Una volta terminate le user story il team ha eseguito un controllo generale per correggere eventuali sviste e per effettuare manutenzioni evolutive.

* La fase di testing è stata sviluppata da tutti i componenti del team, assegnando due responsabili. Durante questa fase, i membri del team si sono tenuti a contatto tramite whatsapp e attraverso un server discord.


## 8.4 Software utilizzati
* Organizzazione e Meeting del lavoro:
    * Discord, per le riunioni interne al team.
    * Whatsapp, per comunicazione veloce.
    * Microsoft Teams, dove venivano deiniti i compiti per ogni Sprint.

* Ambiente di sviluppo:
    * Visual Studio Code, è stato utilizzato questo IDE poichè era un IDE comune a tutti. In più si è potuto aggiungere facilmente Gradle che ha permesso di verificare il CheckStyle del codice e eventuali errori di SpotBugs.

* Software per la creazione di diagrammi
    * StarUML , utilizzato per creare ad esempio il modello di dominio.
    * PantUML , utilizzato per creare ad esempio il diagramma delle classi.

## 8.5 Comunicazione interna al team

![discord](./img/discord.jpeg)

In questa foto si può notare come Discord sia stato utile per lo svolgimento del lavoro, grazie all'uso della condivisione dello schermo e canali vocali.

# 9. Analisi retrospettiva
In questa sezione verrà esaminata l’analisi retrospettiva dello sviluppo del progetto utilizzando il modello “Arrabbiato, Triste, Felice”. I dettagli relativi agli Sprint 0 e 1:

## 9.1 **Sprint 0**:
Ecco un riepilogo dell'analisi retrospettiva dello sprint 0:

![retrospettiva](./img/retrospettiva.png)

## 9.2 **Sprint 1**:
 Ecco un riepilogo dell'analisi retrospettiva dello sprint 1:

![retrospettiva1](./img/retrospettiva1.png)

## Problemi identificati e Azioni correttive 
**1. Carico di lavoro non bilanciato:**

* Azione correttiva: Rivedere la distribuzione del lavoro tra i membri del team per assicurarsi che sia equa. Utilizzare strumenti di gestione del progetto per monitorare il carico di lavoro e fare aggiustamenti periodici.

**2. Atteggiamenti non professionali:** 

* Azione correttiva: Organizzare workshop sulla professionalità e il lavoro di squadra. Stabilire e comunicare chiaramente le aspettative di comportamento all'interno del team.

**3. Poca comunicazione e freintendimenti:**

* Azione correttiva: Implementare riunioni regolari di aggiornamento e feedback. 

**4. Difficoltà nell'organizzarsi per lavorare in coppia:** 

* Azione correttiva: Fornire formazione su tecniche di collaborazione e strumenti di lavoro condiviso

**5. Tempi più lunghi del previsto:**

* Azione correttiva: Migliorare la pianificazione e l'estimazione dei tempi dei progetti. Utilizzare metodologie agili per iterare e adattarsi più velocemente alle scadenze.

**6. Mancanza di supporto del team:** 

* Azione correttiva:  Creare un ambiente di lavoro che incoraggi il supporto reciproco. 
