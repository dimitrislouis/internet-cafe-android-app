package gr.softeng.team14.view.event;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Event;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    public interface OnEventClickListener {
        void onEventClick(Event event);
    }

    private List<Event> eventList;
    private OnEventClickListener listener;

    public EventAdapter(List<Event> eventList, OnEventClickListener listener) {
        this.eventList = eventList;
        this.listener = listener;
    }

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


        if (event.getDate() != null) {
            holder.txtDate.setText(event.getDate().toString().replace("T", " "));
        } else {
            holder.txtDate.setText("N/A");
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEventClick(event);
            }
        });
    }

    @Override
    public int getItemCount() { return eventList.size(); }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle;
        TextView txtDate;

        public EventViewHolder(View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.eventTitle);
            txtDate = itemView.findViewById(R.id.eventDate);
        }
    }
}