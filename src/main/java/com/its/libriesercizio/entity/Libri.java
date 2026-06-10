package com.its.libriesercizio.entity;

/**
 * ENTITY - Libri
 *
 * Rappresenta il modello dati di un libro.
 * Questa classe è un semplice POJO (Plain Old Java Object): contiene
 * solo campi privati con i relativi getter e setter.
 * In un progetto con database, questa classe verrebbe annotata con @Entity
 * per essere mappata su una tabella del DB.
 */
public class Libri {

    private int id;        // identificatore univoco del libro
    private String titolo; // titolo del libro
    private String autore; // nome dell'autore
    private int codice;    // codice numerico del libro (es. ISBN semplificato)

    // Costruttore vuoto: necessario per la deserializzazione JSON (es. @RequestBody)
    public Libri() {}

    // Costruttore completo: utile per creare oggetti in modo rapido
    public Libri(int id, String titolo, String autore, int codice) {
        this.id = id;
        this.titolo = titolo;
        this.autore = autore;
        this.codice = codice;
    }

    // --- Getter e Setter ---
    // I campi sono privati (incapsulamento): si accede a loro solo tramite questi metodi

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getTitolo() {return titolo;}
    public void setTitolo(String titolo) {this.titolo = titolo;}
    public String getAutore() {return autore;}
    public void setAutore(String autore) {this.autore = autore;}
    public int getCodice() {return codice;}
    public void setCodice(int codice) {this.codice = codice;}
}
