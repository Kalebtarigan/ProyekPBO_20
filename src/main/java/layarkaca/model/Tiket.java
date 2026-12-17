package layarkaca.model;

import java.time.LocalDate;

public class Tiket {
    public enum Status { AKTIF, DIBATALKAN }

    private final String idTiket;       // contoh: PM001
    private final int idPemesan;
    private final int idFilm;
    private final int jumlahTiket;
    private final LocalDate tanggalPemesanan;
    private final double harga;         // total harga
    private Status status = Status.AKTIF;

    public Tiket(String idTiket, int idPemesan, int idFilm, int jumlahTiket,
                 LocalDate tanggalPemesanan, double harga) {
        if (harga <= 0) throw new IllegalArgumentException("Harga harus lebih dari 0");
        this.idTiket = idTiket;
        this.idPemesan = idPemesan;
        this.idFilm = idFilm;
        this.jumlahTiket = jumlahTiket;
        this.tanggalPemesanan = tanggalPemesanan;
        this.harga = harga;
    }

    public String getIdTiket() { return idTiket; }
    public int getIdPemesan() { return idPemesan; }
    public int getIdFilm() { return idFilm; }
    public int getJumlahTiket() { return jumlahTiket; }
    public LocalDate getTanggalPemesanan() { return tanggalPemesanan; }
    public double getHarga() { return harga; }
    public Status getStatus() { return status; }
    public boolean isAktif() { return status == Status.AKTIF; }
    public void batalkan() { status = Status.DIBATALKAN; }
}
