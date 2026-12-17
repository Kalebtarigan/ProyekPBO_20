package layarkaca.view;

import layarkaca.controller.AuthController;
import layarkaca.controller.TiketController;
import layarkaca.model.Film;
import layarkaca.model.Pemesan;
import layarkaca.model.Tiket;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MenuView {
    private final Scanner in = new Scanner(System.in);
    private final AuthController auth;
    private final TiketController tiketCtrl;

    public MenuView(AuthController auth, TiketController tiketCtrl) {
        this.auth = auth;
        this.tiketCtrl = tiketCtrl;
    }

    public void mulai() {
        while (true) {
            System.out.println("\n=== LayarKaca ===");
            System.out.println("1. Login");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            String pilih = in.nextLine().trim();
            if (pilih.equals("0")) { System.out.println("Terima kasih."); return; }
            if (pilih.equals("1")) {
                Pemesan p = prosesLogin();
                if (p != null) menuPemesan(p);
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private Pemesan prosesLogin() {
        for (int i = 1; i <= AuthController.MAKS_PERCOBAAN; i++) {
            System.out.print("Email   : ");
            String email = in.nextLine().trim();
            System.out.print("Password: ");
            String pass = in.nextLine().trim();
            Optional<Pemesan> p = auth.login(email, pass);
            if (p.isPresent()) {
                System.out.println("Selamat datang, " + p.get().getNamaPemesan() + "!");
                return p.get();
            }
            System.out.println("Login gagal (" + i + "/" + AuthController.MAKS_PERCOBAAN + ")");
        }
        System.out.println("Sesi login berakhir.");
        return null;
    }

    private void menuPemesan(Pemesan p) {
        while (true) {
            System.out.println("\n--- Menu Pemesan ---");
            System.out.println("1. Lihat film");
            System.out.println("2. Cari film");
            System.out.println("3. Pesan tiket");
            System.out.println("4. Lihat tiket saya");
            System.out.println("5. Batalkan tiket");
            System.out.println("0. Logout");
            System.out.print("Pilih: ");
            switch (in.nextLine().trim()) {
                case "1" -> tampilFilm(tiketCtrl.daftarFilm());
                case "2" -> {
                    System.out.print("Kata kunci: ");
                    tampilFilm(tiketCtrl.cariFilmByNama(in.nextLine()));
                }
                case "3" -> pesan(p);
                case "4" -> tampilTiket(tiketCtrl.tiketMilik(p));
                case "5" -> batal(p);
                case "0" -> { return; }
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private void tampilFilm(List<Film> list) {
        if (list.isEmpty()) { System.out.println("Film tidak ditemukan."); return; }
        for (Film f : list)
            System.out.printf("[%d] %-20s %-12s Rp%,.0f  kuota: %d%n",
                    f.getIdFilm(), f.getNamaFilm(), f.getKategori(), f.getHargaTiket(), f.getKuota());
    }

    private void tampilTiket(List<Tiket> list) {
        if (list.isEmpty()) { System.out.println("Belum ada tiket."); return; }
        for (Tiket t : list)
            System.out.printf("%s | film %d | %d tiket | Rp%,.0f | %s%n",
                    t.getIdTiket(), t.getIdFilm(), t.getJumlahTiket(), t.getHarga(), t.getStatus());
    }

    private void pesan(Pemesan p) {
        tampilFilm(tiketCtrl.daftarFilm());
        try {
            System.out.print("ID film: ");
            int id = Integer.parseInt(in.nextLine().trim());
            System.out.print("Jumlah : ");
            int jml = Integer.parseInt(in.nextLine().trim());
            Film f = tiketCtrl.cariFilmById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Film tidak ditemukan"));
            Tiket t = tiketCtrl.pesan(p, f, jml);
            System.out.println("Berhasil! Kode tiket: " + t.getIdTiket());
        } catch (NumberFormatException e) {
            System.out.println("Input harus angka.");
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private void batal(Pemesan p) {
        System.out.print("Kode tiket: ");
        try {
            tiketCtrl.batalkan(p, in.nextLine().trim());
            System.out.println("Tiket dibatalkan.");
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }
}
