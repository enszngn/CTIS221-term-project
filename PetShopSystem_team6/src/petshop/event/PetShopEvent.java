package petshop.event;

// Event object that PetShopSystem sends to its listeners. The fields cannot change.
public class PetShopEvent {

    private final EventType type;
    private final Object source;
    private final String message;

    // Creates an event.
    // Null values are accepted.
    public PetShopEvent(EventType type, Object source, String message) {
        this.type = type;
        this.source = source;
        this.message = message;
    }

    // Returns the event type.
    public EventType getType() {
        return type;
    }

    // Returns the object the event is about. It must be cast to use it (e.g. (Pet) e.getSource()).
    public Object getSource() {
        return source;
    }

    // Returns the message.
    public String getMessage() {
        return message;
    }
}
