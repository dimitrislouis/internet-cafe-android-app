package gr.softeng.team14.view.start;

import gr.softeng.team14.memorydao.MemoryInitializer;

public class StartPresenter {

    private StartView view;

    private static boolean dataInitialized = false;

    public void setView(StartView view) {
        this.view = view;


        if (!dataInitialized) {
            new MemoryInitializer().prepareData();
            dataInitialized = true;
        }
    }

    public void onLoginPressed() {
        if (view != null) {
            view.navigateToLogin();
        }
    }

    public void onRegisterPressed() {
        if (view != null) {
            view.navigateToRegister();
        }
    }
}