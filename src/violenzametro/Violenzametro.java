package violenzametro;

/**
 * Il "Violenzametro" dei Carabinieri: 16 situazioni divise in 3 fasce di gravità.
 *   livello 1 (fascia gialla)    -> FAI ATTENZIONE
 *   livello 2 (fascia arancione) -> CHIEDI SUPPORTO
 *   livello 3 (fascia rossa)     -> CHIAMA 112
 * Il livello di criticità è quello della situazione PIÙ GRAVE tra quelle segnalate.
 *
 * Nessuna stampa nei metodi, tranne visualizza().
 */
public class Violenzametro {

    // ===== Attributi =====
    private  String[] situazioni;   // il testo di ogni situazione
    private  int[] livelli;         // la fascia di ogni situazione: 1, 2 o 3
    private  boolean[] risposte;    // true = "sì, mi è capitato / mi capita"

    // ===== Costruttore: crea il questionario =====
    public Violenzametro() {
        situazioni = new String[] {
            // fascia gialla (livello 1)
            "Ti ignora",
            "Ti inganna",
            "Ti sminuisce",
            "Ti umilia",
            "Ti controlla",
            // fascia arancione (livello 2)
            "Ti ricatta",
            "Ti isola",
            "Ti provoca sensi di colpa",
            "Ti perseguita",
            "Ti maltratta",
            // fascia rossa (livello 3)
            "Con lui non ti senti al sicuro",
            "Ti colpisce/ferisce",
            "Ti minaccia di morte",
            "Ti minaccia con armi",
            "Ti costringe ad avere rapporti sessuali",
            "Pensi che potrebbe essere capace di ucciderti o farsi del male"
        };

        livelli = new int[] {
            1, 1, 1, 1, 1,
            2, 2, 2, 2, 2,
            3, 3, 3, 3, 3, 3
        };

        risposte = new boolean[situazioni.length];   // all'inizio tutte false
    }

    // ===== Metodi di accesso al questionario =====

    /** Quante situazioni ha il questionario. */
    public int getNumSituazioni() {
        return situazioni.length;
    }

    /** Il testo della situazione in posizione i (stringa vuota se i non è valido). */
    public String getSituazione(int i) {
            if (i < 0 || i >= situazioni.length) {
                return "";
            }
            return situazioni[i];
    }

    /** La fascia (1, 2 o 3) della situazione in posizione i (0 se i non è valido). */
    public int getLivelloSituazione(int i) {
        if (i < 0 || i >= livelli.length) {
            return 0;
        }
        return livelli[i];
    }

    // ===== Risposte =====

    /** Registra la risposta alla situazione i. Se i non è valido non fa nulla. */
    public void setRisposta(int i, boolean risp) {
        if (i >= 0 && i < risposte.length) {
            risposte[i] = risp;
        }
    }

    /** La risposta data alla situazione i (false se i non è valido). */
    public boolean getRisposta(int i) {
        if (i < 0 || i >= risposte.length) {
            return false;
        }
        return risposte[i];
    }

    /** Cancella tutte le risposte, per ricominciare. */
    public void azzera() {
        for (int i = 0; i < risposte.length; i++) {
            risposte[i] = false;
        }
    }

    // ===== Valutazione =====

    /** Quante situazioni sono state segnalate in tutto. */
    public int contaSi() {
        int conta = 0;
        for (int i = 0; i < risposte.length; i++) {
            if (risposte[i]==true) {
                conta++;
            }
        }
        return conta;
    }

    /** Quante situazioni sono state segnalate nella fascia indicata. */
    public int contaSiPerLivello(int livello) {
        int conta = 0;
        for (int i = 0; i < risposte.length; i++) {
            if (risposte[i] && livelli[i] == livello) {
                conta++;
            }
        }
        return conta;
    }

    /** Quante situazioni appartengono alla fascia indicata. */
    public int contaSituazioniPerLivello(int livello) {
        int conta = 0;
        for (int i = 0; i < livelli.length; i++) {
            if (livelli[i] == livello) {
                conta++;
            }
        }
        return conta;
    }

    /**
     * Il livello di criticità: la fascia più grave tra le situazioni segnalate.
     * 0 = nessuna situazione segnalata.
     */
    public int getLivello() {
        int max = 0;
        for (int i = 0; i < risposte.length; i++) {
            if (risposte[i] && livelli[i] > max) {
                max = livelli[i];
            }
        }
        return max;
    }

    /** Il nome del livello raggiunto. */
    public String getNomeLivello() {
        switch (getLivello()) {
            case 1:
                return "FAI ATTENZIONE (fascia gialla)";
            case 2:
                return "CHIEDI SUPPORTO (fascia arancione)";
            case 3:
                return "CHIAMA 112 (fascia rossa)";
            default:
                return "Nessuna situazione segnalata";
        }
    }

    /** I consigli del Violenzametro per il livello raggiunto. */
    public String getConsiglio() {
        switch (getLivello()) {
            case 1:
                return "Il rapporto con il tuo partner potrebbe peggiorare!\n"
                        + "Parlane con i tuoi familiari e amici.\n"
                        + "Richiedi un supporto psicologico.";
            case 2:
                return "Chiama il numero di pubblica utilità 1522.\n"
                        + "Rivolgiti a un centro antiviolenza.";
            case 3:
                return "Chiama il 112 per richiedere l'aiuto delle forze dell'ordine.\n"
                        + "Recati in una qualsiasi caserma dei Carabinieri o in un commissariato di polizia per denunciare.\n"
                        + "Se sei ferita chiama il 112 o recati al pronto soccorso.";
            default:
                return "Nessuna delle situazioni descritte ti riguarda.\n"
                        + "Se qualcosa ti preoccupa, parlane con una persona di fiducia.";
        }
    }

    // ===== Stampa =====

    /** Stampa il riepilogo delle risposte e l'esito. */
    public void visualizza() {
        System.out.println("========== ESITO DEL VIOLENZAMETRO ==========");
        System.out.println("Situazioni segnalate: " + contaSi() + " su " + situazioni.length);
        System.out.println("  fascia gialla:    " + contaSiPerLivello(1) + " su " + contaSituazioniPerLivello(1));
        System.out.println("  fascia arancione: " + contaSiPerLivello(2) + " su " + contaSituazioniPerLivello(2));
        System.out.println("  fascia rossa:     " + contaSiPerLivello(3) + " su " + contaSituazioniPerLivello(3));

        if (contaSi() > 0) {
            System.out.println("Hai segnalato:");
            for (int i = 0; i < situazioni.length; i++) {
                if (risposte[i]) {
                    System.out.println("  - " + situazioni[i] + "  [livello " + livelli[i] + "]");
                }
            }
        }

        System.out.println();
        System.out.println("LIVELLO: " + getNomeLivello());
        System.out.println(getConsiglio());
        System.out.println("=============================================");
    }
}
