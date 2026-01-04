package gr.softeng.team14.view.start;

import gr.softeng.team14.memorydao.MemoryInitializer;

public class StartPresenter {

    private StartView view;
    // Static flag για να εξασφαλίσουμε ότι τα δεδομένα θα φορτωθούν μόνο ΜΙΑ φορά
    private static boolean dataInitialized = false;

    public void setView(StartView view) {
        this.view = view;

        // Καλούμε τον MemoryInitializer μόνο αν δεν έχει τρέξει ήδη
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