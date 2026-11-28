package violenzametro;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Violenzametro v = new Violenzametro();

        String ancora;
        do {
            v.azzera();

            System.out.println();
            System.out.println("================ VIOLENZAMETRO ================");
            System.out.println("Pensa al tuo partner o ex partner.");
            System.out.println("Per ogni situazione rispondi s (sì) se ti è capitato");
            System.out.println("o ti capita, n (no) altrimenti.");
            System.out.println();

            // Il questionario: una domanda per ogni situazione
            for (int i = 0; i < v.getNumSituazioni(); i++) {
                String risposta;
                do {
                    System.out.print((i + 1) + "/" + v.getNumSituazioni() + "  "
                            + v.getSituazione(i) + "? (s/n): ");
                    risposta = sc.nextLine().trim().toLowerCase();
                } while (!risposta.equals("s") && !risposta.equals("n"));

                v.setRisposta(i, risposta.equals("s"));
            }

            // L'esito
            System.out.println();
            v.visualizza();

            // Le informazioni utili si mostrano sempre, qualunque sia l'esito
            System.out.println("Numero antiviolenza e stalking: 1522 (gratuito, attivo 24 ore su 24)");
            System.out.println("Emergenze: 112");
            System.out.println("Per saperne di più: www.carabinieri.it");
            System.out.println("Questo programma è uno strumento didattico e non sostituisce");
            System.out.println("il parere di professionisti e centri antiviolenza.");

            do {
                System.out.print("Vuoi rifare il questionario? (s/n): ");
                ancora = sc.nextLine().trim().toLowerCase();
            } while (!ancora.equals("s") && !ancora.equals("n"));

        } while (ancora.equals("s"));

        System.out.println("Arrivederci.");
        sc.close();
    }
}
