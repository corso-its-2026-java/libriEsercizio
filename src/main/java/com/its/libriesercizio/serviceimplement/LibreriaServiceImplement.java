package com.its.libriesercizio.serviceimplement;

import com.its.libriesercizio.entity.Libri;
import com.its.libriesercizio.service.LibreriaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * SERVICE IMPLEMENTATION - LibreriaServiceImplement
 *
 * Implementa concretamente l'interfaccia LibreriaService.
 * Contiene tutta la logica di business dell'applicazione.
 *
 * @Service → dice a Spring che questa classe è un componente di servizio.
 * Spring la registra nel suo contesto e la rende disponibile per l'iniezione
 * tramite @Autowired nel controller.
 *
 * NOTA: in questo progetto i dati sono tenuti in una lista in memoria (no DB).
 * In un'app reale, qui si inietterebbe un Repository JPA per accedere al database.
 */
@Service
public class LibreriaServiceImplement implements LibreriaService {

    // Lista in memoria che funge da "database" temporaneo per i libri
    private List<Libri> libri = new ArrayList<>();

    /**
     * COSTRUTTORE
     * Popola la lista con 3 libri di esempio all'avvio dell'applicazione.
     * Viene chiamato automaticamente da Spring quando crea il bean.
     */
    public LibreriaServiceImplement()
    {
        Libri libri1 = new Libri();
        libri1.setId(1);
        libri1.setTitolo("Harry");
        libri1.setAutore("JK");
        libri1.setCodice(12);
        libri.add(libri1);

        Libri libri2 = new Libri();
        libri2.setId(2);
        libri2.setTitolo("Potter");
        libri2.setAutore("KJ");
        libri2.setCodice(13);
        libri.add(libri2);

        Libri libri3 = new Libri();
        libri3.setId(3);
        libri3.setTitolo("HarryPotter");
        libri3.setAutore("JKJ");
        libri3.setCodice(12);
        libri.add(libri3);
    }

    /**
     * Restituisce tutti i libri nella lista.
     * Se la lista è vuota, ritorna una nuova ArrayList vuota (mai null).
     * Restituire una lista vuota invece di null evita NullPointerException al chiamante.
     */
    @Override
    public List<Libri> getAll() {
        if(libri.isEmpty())
            return new ArrayList<>();
        else
            return libri;
    }

    /**
     * Aggiunge un nuovo libro alla lista dopo aver validato i campi.
     * Controllo: tutti i campi devono essere non-null e i valori numerici > 0.
     * Se la validazione passa, il libro viene aggiunto e si ritorna un messaggio di successo.
     * Altrimenti si ritorna un messaggio di errore.
     *
     * NOTA: il libro viene effettivamente aggiunto alla lista solo se valido
     * (la chiamata libri.add(libri) manca nel codice attuale — da aggiungere se serve).
     */
    @Override
    public String create(Libri libri) {
        String msg = "";

        // Validazione: verifica che il libro non sia null e che tutti i campi siano valorizzati
        if(libri != null && libri.getAutore() != null && libri.getTitolo() != null && libri.getId() > 0 && libri.getCodice() > 0)
        {
            msg = "Libro registrato con successo";
        }
        else
        {
            msg = "Libro non è stato registrato";
        }

        return msg;
    }

    /**
     * Cerca un libro per ID e lo rimuove dalla lista.
     * Scorre la lista con un for-each; appena trova l'ID corrispondente:
     *   - rimuove il libro dalla lista
     *   - restituisce 1 (trovato e rimosso)
     * Se nessun libro ha quell'ID, restituisce 0 (non trovato).
     * Il controller usa questo valore per decidere il messaggio da mostrare.
     */
    @Override
    public int delete(int id) {
        for(Libri libro : libri) {
            if(libro.getId() == id) {
                libri.remove(libro);
                return 1; // eliminazione riuscita
            }
        }
        return 0; // libro non trovato
    }

    /**
     * Cerca e restituisce un libro per ID.
     * Scorre la lista: se trova una corrispondenza restituisce l'oggetto Libri.
     * Se non esiste nessun libro con quell'ID, restituisce null.
     */
    public Libri getByID(int id) {
        for(Libri libro : libri) {
            if(libro.getId() == id) {
                return libro;
            }
        }
        return null; // nessun libro trovato con quell'ID
    }
}
