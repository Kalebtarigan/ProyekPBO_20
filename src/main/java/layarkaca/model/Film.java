package layarkaca.model;

public class Film {
    private final int idFilm;
    private final String namaFilm;
    private final double hargaTiket;
    private final String kategori;
    private int kuota;

    public Film(int idFilm, String namaFilm, double hargaTiket, String kategori, int kuota) {
        if (hargaTiket <= 0) throw new IllegalArgumentException("Harga harus lebih dari 0");
        if (kuota < 0) throw new IllegalArgumentException("Kuota tidak boleh negatif");
        this.idFilm = idFilm;
        this.namaFilm = namaFilm;
        this.hargaTiket = hargaTiket;
        this.kategori = kategori;
        this.kuota = kuota;
    }

    public int getIdFilm() { return idFilm; }
    public String getNamaFilm() { return namaFilm; }
    public double getHargaTiket() { return hargaTiket; }
    public String getKategori() { return kategori; }
    public int getKuota() { return kuota; }

    public boolean cukup(int jumlah) { return jumlah > 0 && kuota >= jumlah; }
    public void kurangiKuota(int jumlah) { kuota -= jumlah; }
    public void tambahKuota(int jumlah) { kuota += jumlah; }
}
