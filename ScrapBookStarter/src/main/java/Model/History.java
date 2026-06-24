package Model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class History {
    public static final String PROPERTY_ENTRY_ADDED = "entryAdded";
    public static final String PROPERTY_CURRENTLY_SHOWING = "currentlyShowing";

    private final ArrayList<Entry> entries;
    private final PropertyChangeSupport propertyChangeSupport;
    private Entry currentlyShowing;

    public History() {
        this.entries = new ArrayList<>();
        this.propertyChangeSupport = new PropertyChangeSupport(this);
    }

    public void addEntry(Entry entry) {
        if (entry != null) {
            entries.add(entry);
            propertyChangeSupport.firePropertyChange(PROPERTY_ENTRY_ADDED, null, entry);
            setCurrentlyShowing(entry);
        }
    }

    public Entry getEntry(int index) {
        return entries.get(index);
    }

    public int size() {
        return entries.size();
    }

    public List<Entry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public Entry getCurrentlyShowing() {
        return currentlyShowing;
    }

    public void setCurrentlyShowingIndex(int index) {
        if (index < 0 || index >= entries.size()) {
            setCurrentlyShowing(null);
            return;
        }
        setCurrentlyShowing(entries.get(index));
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.removePropertyChangeListener(listener);
    }

    private void setCurrentlyShowing(Entry newCurrentlyShowing) {
        Entry oldCurrentlyShowing = this.currentlyShowing;
        if (oldCurrentlyShowing == newCurrentlyShowing) {
            return;
        }
        this.currentlyShowing = newCurrentlyShowing;
        propertyChangeSupport.firePropertyChange(PROPERTY_CURRENTLY_SHOWING, oldCurrentlyShowing, newCurrentlyShowing);
    }
}
