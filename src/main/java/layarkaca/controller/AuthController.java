package layarkaca.controller;

import layarkaca.model.DataStore;
import layarkaca.model.Pemesan;
import java.util.Optional;

public class AuthController {
    public static final int MAKS_PERCOBAAN = 3;
    private final DataStore store;

    public AuthController(DataStore store) { this.store = store; }

    public Optional<Pemesan> login(String email, String password) {
        return store.getDaftarPemesan().stream()
                .filter(p -> p.getEmail().equalsIgnoreCase(email) && p.cocokPassword(password))
                .findFirst();
    }
}
