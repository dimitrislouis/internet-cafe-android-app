package gr.softeng.team14.view.register;

public class RegisterViewStub implements RegisterView {
        String successMsg = "";
        String errorMsg = "";

        @Override
        public void showSuccessMessage(String message) { successMsg = message; }
        @Override
        public void showError(String message) { errorMsg = message; }
        @Override
        public void finishActivity() {}
}
