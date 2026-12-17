package layarkaca.controller;

import layarkaca.model.DataStore;
import layarkaca.model.Film;
import layarkaca.model.Pemesan;
import layarkaca.model.Tiket;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TiketControllerTest {

    @Test
    void pesanTiket_berhasil_mengurangiKuotaDanMembuatKodeUnik() {
        DataStore store = DataStore.dataAwal();
        TiketController ctrl = new TiketController(store);
        Pemesan pemesan = store.getDaftarPemesan().get(0);
        Film film = store.getDaftarFilm().get(0);   // kuota awal 100

        Tiket tiket = ctrl.pesan(pemesan, film, 2);

        assertEquals("PM001", tiket.getIdTiket());
        assertEquals(98, film.getKuota());
        assertEquals(100000.0, tiket.getHarga());
        assertTrue(tiket.isAktif());
    }
}
