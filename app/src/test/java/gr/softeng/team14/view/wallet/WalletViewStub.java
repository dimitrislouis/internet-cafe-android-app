package gr.softeng.team14.view.wallet;

public class WalletViewStub implements WalletView {
        String toastMsg = "";

        @Override
        public void setBalance(String amount) {
            // Δεν χρειάζεται έλεγχος εδώ για τη λογική του Presenter στα συγκεκριμένα tests
        }

        @Override
        public void showToast(String message) {
            toastMsg = message;
        }
}
