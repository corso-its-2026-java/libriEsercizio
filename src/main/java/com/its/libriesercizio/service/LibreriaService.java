package com.its.libriesercizio.service;

import com.its.libriesercizio.entity.Libri;

import java.util.List;

/**
 * SERVICE INTERFACE - LibreriaService
 *
 * Definisce il "contratto" delle operazioni disponibili sulla libreria.
 * È un'interfaccia: non contiene logica, solo le firme dei metodi.
 *
 * Perché usare un'interfaccia?
 * - Separa "cosa fa" (interfaccia) da "come lo fa" (implementazione).
 * - Permette di avere più implementazioni (es. una con DB, una in memoria)
 *   senza cambiare il controller che la usa.
 * - Favorisce il testing: si può sostituire con un mock nei test.
 */
public interface LibreriaService {

    // Restituisce tutti i libri presenti nella lista
    List<Libri> getAll();

    // Aggiunge un libro e restituisce un messaggio di esito
    String create(Libri libri);

    // Elimina un libro per ID; restituisce 1 se trovato e rimosso, 0 altrimenti
    int delete(int id);

    // Cerca e restituisce un libro per ID; null se non esiste
    Libri getByID(int id);
}
