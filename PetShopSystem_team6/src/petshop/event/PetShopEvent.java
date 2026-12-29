package petshop.event;

/** Carries the type, source and message of a shop record change. */
public class PetShopEvent {

    private final EventType type;

    private final Object source;

    private final String message;

    public PetShopEvent(EventType type, Object source, String message) {
        this.type = type;
        this.source = source;
        this.message = message;
    }

    public EventType getType() {
        return type;
    }

    public Object getSource() {
        return source;
    }

    public String getMessage() {
        return message;
    }
}
