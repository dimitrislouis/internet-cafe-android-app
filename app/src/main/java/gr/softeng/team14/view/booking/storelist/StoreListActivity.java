package gr.softeng.team14.view.booking.reservation;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.LocalDateTime;
import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Reservation;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class ReservationActivity extends AppCompatActivity {

    private PC selectedPC;
    private EditText etDuration;
    private TextView tvPCInfo, tvPricePreview;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reservation);

        // Ρύθμιση των insets για EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Λήψη του ID του υπολογιστή από το Intent
        int pcId = getIntent().getIntExtra("PC_ID", -1);
        selectedPC = findPCById(pcId);

        if (selectedPC == null) {
            Toast.makeText(this, "Σφάλμα: Ο υπολογιστής δεν βρέθηκε.", Toast.LENGTH_SHORT).show();
            finish(); // Κλείσιμο αν δεν βρεθεί PC
            return;
        }

        // 2. Αρχικοποίηση UI (Θα χρειαστεί να προσθέσεις αυτά τα IDs στο XML σου)
        tvPCInfo = findViewById(R.id.tvPCInfo); // Π.χ. "Υπολογιστής #5"
        etDuration = findViewById(R.id.etDuration); // Πεδίο για ώρες (InputType: number)
        btnConfirm = findViewById(R.id.btnConfirmReservation); // Κουμπί "Ολοκλήρωση"

        tvPCInfo.setText("Κράτηση για τον Υπολογιστή #" + selectedPC.getID());

        // 3. Λογική Κράτησης στο Click
        btnConfirm.setOnClickListener(v -> attemptBooking());
    }

    private void attemptBooking() {
        // Έλεγχος αν ο χρήστης έδωσε διάρκεια
        String durationStr = etDuration.getText().toString();
        if (durationStr.isEmpty()) {
            etDuration.setError("Παρακαλώ εισάγετε διάρκεια.");
            return;
        }

        int duration = Integer.parseInt(durationStr);
        if (duration <= 0) {
            etDuration.setError("Η διάρκεια πρέπει να είναι τουλάχιστον 1 ώρα.");
            return;
        }

        Customer customer = MemoryRepository.getInstance().getCurrentCustomer();

        // Δημιουργία αντικειμένου κράτησης (χωρίς να αποθηκευτεί ακόμα)
        Reservation res = new Reservation(LocalDateTime.now(), duration, selectedPC);
        double cost = res.getTotalPrice();

        try {
            // Προσπάθεια χρέωσης
            customer.getDigitalWallet().withdraw(cost);

            // Αν πετύχει η χρέωση, δεσμεύουμε το PC
            selectedPC.setAvailable(false);

            // Εδώ θα μπορούσες να αποθηκεύσεις την κράτηση στο MemoryRepository αν χρειάζεται
            // π.χ. MemoryRepository.getInstance().addReservation(res);

            Toast.makeText(this, "Επιτυχία! Κόστος: " + cost + "€", Toast.LENGTH_LONG).show();

            // Επιστροφή στην προηγούμενη οθόνη
            finish();
        } catch (IllegalStateException e) {
            Toast.makeText(this, "Ανεπαρκές υπόλοιπο: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    // Βοηθητική μέθοδος για εύρεση του PC
    private PC findPCById(int id) {
        // Εδώ υποθέτουμε ότι το MemoryRepository έχει πρόσβαση στη λίστα των PC.
        // Προσαρμόστε ανάλογα με τη δομή του Domain σας.
        // Παράδειγμα:
        /* for (PC pc : MemoryRepository.getInstance().getStore().getPCList()) {
            if (pc.getID() == id) return pc;
        }
        */
        // Για τώρα, επιστρέφουμε null αν δεν υπάρχει υλοποίηση αναζήτησης
        return null;
    }
}