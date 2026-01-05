package gr.softeng.team14.view.admin;

import gr.softeng.team14.util.Session;

public class AdminPresenter {
    private AdminView view;

    public void setView(AdminView view) {
        this.view = view;
    }

    public void onAddEventPressed() {
        view.navigateToAddEvent();
    }

    public void onStatsPressed() {
        view.navigateToStats();
    }

    public void onLogoutPressed() {
        Session.getInstance().logout();
        view.navigateToLogin();
    }
}