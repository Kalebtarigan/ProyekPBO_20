package layarkaca;

import layarkaca.controller.AuthController;
import layarkaca.controller.TiketController;
import layarkaca.model.DataStore;
import layarkaca.view.MenuView;

public class Main {
    public static void main(String[] args) {
        DataStore store = DataStore.dataAwal();
        new MenuView(new AuthController(store), new TiketController(store)).mulai();
    }
}
