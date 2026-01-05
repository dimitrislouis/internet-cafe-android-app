package gr.softeng.team14.view.reservation;

import gr.softeng.team14.view.booking.reservation.ReservationView;

public class ReservationViewStub implements ReservationView {
        String successMsg = "";
        String errorMsg = "";

        @Override
        public void showPCInfo(String pcName) {}
        @Override
        public void showSuccessMessage(String message) { successMsg = message; }
        @Override
        public void showError(String message) { errorMsg = message; }
        @Override
        public void finishActivity() {}
        @Override
        public void navigateToCompleted(String message) { successMsg = message; }

}
