package com.its.libriesercizio.controller;

import com.its.libriesercizio.entity.Libri;
import com.its.libriesercizio.service.LibreriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLLER - LibreriraController
 *
 * È il punto di ingresso HTTP dell'applicazione: riceve le richieste
 * dal client (browser, Postman, ecc.) e delega la logica al Service.
 *
 * @RestController → combina @Controller + @ResponseBody.
 *   Significa che ogni metodo restituisce direttamente dati JSON (non una view HTML).
 *
 * @RequestMapping("/api/libri") → tutti gli endpoint di questa classe
 *   iniziano con il prefisso "/api/libri".
 */
@RestController
@RequestMapping("/api/libri")
public class LibreriraController {

    /**
     * @Autowired → Spring inietta automaticamente l'implementazione di LibreriaService
     * (cioè LibreriaServiceImplement, annotata con @Service).
     * Il controller non sa quale implementazione usa: dipende solo dall'interfaccia.
     * Questo è il principio di Dependency Injection (DI).
     */
    @Autowired
    private LibreriaService libreriaService;

    /**
     * GET /api/libri/elenco
     * Restituisce la lista completa dei libri in formato JSON.
     * Spring converte automaticamente List<Libri> in un array JSON grazie a Jackson.
     */
    @GetMapping("/elenco")
    public List<Libri> getAll() {
        return libreriaService.getAll();
    }

    /**
     * GET /api/libri/salva-libro
     * Riceve un libro nel body della richiesta (JSON) e lo passa al service per salvarlo.
     *
     * @RequestBody → Spring deserializza il JSON in arrivo in un oggetto Libri.
     * Restituisce una stringa con l'esito dell'operazione.
     *
     * NOTA: usare @GetMapping con @RequestBody è una scelta non convenzionale.
     * Normalmente si userebbe @PostMapping per operazioni di creazione.
     */
    @GetMapping("/salva-libro")
    public String create(@RequestBody Libri libri)
    {
        return libreriaService.create(libri);
    }

    /**
     * GET /api/libri/{id}/delete
     * Elimina il libro con l'ID specificato nel path URL.
     *
     * @PathVariable int id → Spring estrae il valore {id} dall'URL
     * e lo passa come parametro al metodo.
     *
     * Il service restituisce 1 (trovato) o 0 (non trovato).
     * Il controller traduce quel numero in un messaggio leggibile per il client.
     *
     * NOTA: anche qui, per una delete si userebbe convenzionalmente @DeleteMapping.
     */
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable int id)
    {
       int result = libreriaService.delete(id);
       if(result == 1)
           return "Libro eliminato";       // libro trovato e rimosso
       else
           return "Libro non presente";   // nessun libro con quell'ID
    }
}
