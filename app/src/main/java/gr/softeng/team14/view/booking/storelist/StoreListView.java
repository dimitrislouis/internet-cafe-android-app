package gr.softeng.team14.view.booking.storelist;

import java.util.List;
import gr.softeng.team14.domain.Store;

/**
 * Interface που ορίζει τις μεθόδους που πρέπει να υλοποιεί το View της οθόνης λίστας καταστημάτων.
 * Επιτρέπει στον Presenter να εμφανίζει τη λίστα των διαθέσιμων καταστημάτων και να διαχειρίζεται την πλοήγηση στην επόμενη οθόνη.
 */
public interface StoreListView {

    /**
     * Εμφανίζει τη λίστα των καταστημάτων στην οθόνη.
     * @param stores Η λίστα με τα αντικείμενα Store που θα προβληθούν.
     */
    void showStoreList(List<Store> stores);

    /**
     * Πλοηγεί τον χρήστη στην οθόνη κράτησης για το επιλεγμένο κατάστημα.
     * @param storeIndex Ο δείκτης του καταστήματος στη λίστα που επιλέχθηκε.
     */
    void navigateToBooking(int storeIndex);
}