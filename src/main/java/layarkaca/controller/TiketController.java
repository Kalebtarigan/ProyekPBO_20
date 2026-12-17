package layarkaca.controller;

import layarkaca.model.DataStore;
import layarkaca.model.Film;
import layarkaca.model.Pemesan;
import layarkaca.model.Tiket;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TiketController {
    public static final int MAKS_TIKET_AKTIF = 5;
    private final DataStore store;
    private int urut = 1;

    public TiketController(DataStore store) { this.store = store; }

    public List<Film> daftarFilm() { return store.getDaftarFilm(); }

    public Optional<Film> cariFilmById(int id) {
        return store.getDaftarFilm().stream().filter(f -> f.getIdFilm() == id).findFirst();
    }

    public List<Film> cariFilmByNama(String kataKunci) {
        String k = kataKunci.toLowerCase();
        return store.getDaftarFilm().stream()
                .filter(f -> f.getNamaFilm().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public List<Tiket> tiketMilik(Pemesan pemesan) {
        return store.getDaftarTiket().stream()
                .filter(t -> t.getIdPemesan() == pemesan.getIdPemesan())
                .collect(Collectors.toList());
    }

    private int tiketAktifUntukFilm(Pemesan pemesan, Film film) {
        return store.getDaftarTiket().stream()
                .filter(t -> t.getIdPemesan() == pemesan.getIdPemesan()
                        && t.getIdFilm() == film.getIdFilm() && t.isAktif())
                .mapToInt(Tiket::getJumlahTiket).sum();
    }

    /** Aturan bisnis 1, 2, 4, 5. Melempar IllegalArgumentException bila melanggar aturan. */
    public Tiket pesan(Pemesan pemesan, Film film, int jumlah) {
        if (!film.cukup(jumlah))
            throw new IllegalArgumentException("Jumlah tiket tidak mencukupi");
        if (tiketAktifUntukFilm(pemesan, film) + jumlah > MAKS_TIKET_AKTIF)
            throw new IllegalArgumentException("Maksimal " + MAKS_TIKET_AKTIF + " tiket aktif per film");

        String kode = String.format("PM%03d", urut++);
        Tiket tiket = new Tiket(kode, pemesan.getIdPemesan(), film.getIdFilm(),
                jumlah, LocalDate.now(), film.getHargaTiket() * jumlah);
        film.kurangiKuota(jumlah);
        store.getDaftarTiket().add(tiket);
        return tiket;
    }

    /** Aturan bisnis 6: tiket tidak dihapus, hanya dibatalkan. */
    public void batalkan(Pemesan pemesan, String idTiket) {
        Tiket t = tiketMilik(pemesan).stream()
                .filter(x -> x.getIdTiket().equalsIgnoreCase(idTiket)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tiket tidak ditemukan"));
        if (!t.isAktif()) throw new IllegalArgumentException("Tiket sudah dibatalkan");
        t.batalkan();
        cariFilmById(t.getIdFilm()).ifPresent(f -> f.tambahKuota(t.getJumlahTiket()));
    }
}
