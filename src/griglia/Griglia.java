// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0, dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né quella della classe.
 */
public class Griglia<T> {
    private List<List<T>> griglia;
    private int righe;
    private int colonne;
    private int caselleVuote;

    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if (righe < 1) {
            throw new IllegalArgumentException("righe deve essere almeno 1");
        }

        if (colonne < 1) {
            throw new IllegalArgumentException("colonne deve essere almeno 1");
        }

        this.righe = righe;
        this.colonne = colonne;
        this.griglia = new ArrayList<>();
        
        for (int i = 0; i < this.righe; i++) {
            ArrayList<T> interno = new ArrayList<>();
            for (int j = 0; j < this.colonne; j++) {
                interno.add(null);
            }

            this.griglia.add(interno);
        }

        this.caselleVuote = righe * colonne;
    }

    /** Quante righe ha la griglia. */
    public int getRighe() {
        return this.righe;
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return this.colonne;
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        if (riga < 0 || riga >= this.getRighe()) {
            return false;
        }

        if (colonna < 0 || colonna >= this.getColonne()) {
            return false;
        }

        return true;
    }

    /** Il valore nella casella, null se è vuota. Se la casella è fuori lancia IllegalArgumentException. */
    public T get(int riga, int colonna) {
        if (!this.isDentro(riga, colonna)) {
            throw new IllegalArgumentException("posizione non compresa nella griglia");
        }
        
        return this.griglia.get(riga).get(colonna);
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if (!this.isDentro(riga, colonna)) {
            throw new IllegalArgumentException("posizione non compresa nella griglia");
        }

        if (valore == null) {
            throw new IllegalArgumentException("valore non può essere null");
        }

        if (this.isVuota(riga, colonna)) {
            this.caselleVuote--;
        }

        this.griglia.get(riga).set(colonna, valore);
    }

    /** Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia IllegalArgumentException. */
    public void svuota(int riga, int colonna) {
        if (!this.isDentro(riga, colonna)) {
            throw new IllegalArgumentException("posizione non compresa nella griglia");
        }

        if (!this.isVuota(riga, colonna)) {
            this.griglia.get(riga).set(colonna, null);
            this.caselleVuote++;
        }
    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        if (!this.isDentro(riga, colonna)) {
            throw new IllegalArgumentException("posizione non compresa nella griglia");
        }

        return this.get(riga, colonna) == null;
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
        return this.caselleVuote == 0;
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare, cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if (riga < 0 || riga >= this.getRighe()) {
            throw new IllegalArgumentException("posizione non compresa nella griglia");
        }

        ArrayList<T> rig = new ArrayList<>();

        for (T ogg : this.griglia.get(riga)) {
            rig.add(ogg);
        }

        return Collections.unmodifiableList(rig);
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
        if (colonna < 0 || colonna >= this.getColonne()) {
            throw new IllegalArgumentException("posizione non compresa nella griglia");
        }

        ArrayList<T> col = new ArrayList<>();
        for (List<T> list : this.griglia) {
            col.add(list.get(colonna));
        }

        return Collections.unmodifiableList(col);
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata, poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
    public List<List<T>> linee() {
        ArrayList<List<T>> linee = new ArrayList<>();

        for (int i = 0; i < this.getRighe(); i++) {
            linee.add(this.riga(i));
        }

        for (int i = 0; i < this.getColonne(); i++) {
            linee.add(this.colonna(i));
        }

        if (this.getRighe() == this.getColonne()) {
            ArrayList<T> diag1 = new ArrayList<>();
            ArrayList<T> diag2 = new ArrayList<>();

            for (int i = 0; i < this.getRighe(); i++) {
                diag1.add(this.get(i, i));
                diag2.add(this.get(i, this.getColonne() - i - 1));
            }

            linee.add(Collections.unmodifiableList(diag1));
            linee.add(Collections.unmodifiableList(diag2));
        }

        return Collections.unmodifiableList(linee);
    }

    private boolean controlloTris(List<T> linea) {
        T primo = linea.get(0);
        if (primo == null) {
            return false;
        }

        for (int i = 1; i < linea.size(); i++) {
            if (!primo.equals(linea.get(i))) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null se nessuno l'ha fatto.
     */
    public T tris() {
        for (List<T> linea : this.linee()) {
            if (controlloTris(linea)) {
                return linea.get(0);
            }
        }
        return null;
    }


    /** La griglia riga per riga, con un punto per le caselle vuote e i valori scritti con il loro toString. */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        return s.toString();
    }
}
