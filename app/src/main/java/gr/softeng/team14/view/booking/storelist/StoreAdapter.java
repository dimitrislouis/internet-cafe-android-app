package gr.softeng.team14.view.booking.storelist;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.view.booking.BookingActivity;

public class StoreAdapter extends RecyclerView.Adapter<StoreAdapter.StoreViewHolder> {

    private List<Store> storeList;

    public StoreAdapter(List<Store> storeList) {
        this.storeList = storeList;
    }

    @NonNull
    @Override
    public StoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_store, parent, false);
        return new StoreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StoreViewHolder holder, int position) {
        Store store = storeList.get(position);
        holder.txtAddress.setText(store.getAddress().getStreet() + " " + store.getAddress().getNumber());
        holder.txtHours.setText("Ωράριο: " + store.getOperating_hours());

        // Με το κλικ, στέλνουμε τον χρήστη στην BookingActivity για το συγκεκριμένο κατάστημα
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), BookingActivity.class);
            intent.putExtra("STORE_INDEX", position);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return storeList.size();
    }

    static class StoreViewHolder extends RecyclerView.ViewHolder {
        TextView txtAddress, txtHours;
        public StoreViewHolder(@NonNull View itemView) {
            super(itemView);
            txtAddress = itemView.findViewById(R.id.storeAddress);
            txtHours = itemView.findViewById(R.id.storeHours);
        }
    }
}