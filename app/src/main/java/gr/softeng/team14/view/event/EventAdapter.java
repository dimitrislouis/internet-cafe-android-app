package gr.softeng.team14.view.event;

import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Event;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {
    private List<Event> eventList;

    public EventAdapter(List<Event> eventList) { this.eventList = eventList; }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        Event event = eventList.get(position);
        holder.txtTitle.setText(event.getTitle());

        // Εμφάνιση Description & Requirements με το πάτημα
        holder.itemView.setOnClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle(event.getTitle())
                    .setMessage("Περιγραφή: " + event.getDescription() + "\n\nΑπαιτήσεις: " + event.getRequirements())
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() { return eventList.size(); }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle;
        public EventViewHolder(View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.eventTitle);
        }
    }
}