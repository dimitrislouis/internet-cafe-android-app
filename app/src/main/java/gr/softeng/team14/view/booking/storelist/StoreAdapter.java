package gr.softeng.team14.view.booking.storelist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Store;

public class StoreAdapter extends RecyclerView.Adapter<StoreAdapter.StoreViewHolder> {

    // Interface για να επικοινωνούμε με το Activity
    public interface OnStoreClickListener {
        void onStoreClick(int position);
    }

    private List<Store> storeList;
    private OnStoreClickListener listener;

    public StoreAdapter(List<Store> storeList, OnStoreClickListener listener) {
        this.storeList = storeList;
        this.listener = listener;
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

        // Αντί για Intent, καλούμε τον listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStoreClick(position);
            }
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