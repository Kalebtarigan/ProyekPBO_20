package layarkaca.model;

import java.util.ArrayList;
import java.util.List;

/** Penyimpanan data di memori (ArrayList). Pada tahap lanjut bisa diganti CSV. */
public class DataStore {
    private final List<Pemesan> daftarPemesan = new ArrayList<>();
    private final List<Film> daftarFilm = new ArrayList<>();
    private final List<Tiket> daftarTiket = new ArrayList<>();

    public List<Pemesan> getDaftarPemesan() { return daftarPemesan; }
    public List<Film> getDaftarFilm() { return daftarFilm; }
    public List<Tiket> getDaftarTiket() { return daftarTiket; }

    /** Data awal untuk demo. */
    public static DataStore dataAwal() {
        DataStore ds = new DataStore();
        ds.daftarPemesan.add(new Pemesan(1, "Kaleb", "081234567890", "kaleb@del.ac.id", "12345"));
        ds.daftarFilm.add(new Film(1, "Laskar Pelangi 2", 50000, "Drama", 100));
        ds.daftarFilm.add(new Film(2, "Petualangan Del", 45000, "Petualangan", 80));
        ds.daftarFilm.add(new Film(3, "Malam Jumat", 40000, "Horor", 60));
        return ds;
    }
}
