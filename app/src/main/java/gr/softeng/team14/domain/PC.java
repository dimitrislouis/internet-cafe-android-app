package gr.softeng.team14.domain;

public class PC {
    private int ID;
    private boolean available = true;

    private Store store;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public PC(Store store, int ID){
        this.store = store;
        this.ID = ID;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
