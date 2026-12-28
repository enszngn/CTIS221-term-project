package petshop.event;

// TODO: Auto-generated Javadoc
/**
 * The Class PetShopEvent.
 */
public class PetShopEvent {

    /** The type. */
    private final EventType type;
    
    /** The source. */
    private final Object source;
    
    /** The message. */
    private final String message;

    /**
     * Instantiates a new pet shop event.
     *
     * @param type the type
     * @param source the source
     * @param message the message
     */
    public PetShopEvent(EventType type, Object source, String message) {
        this.type = type;
        this.source = source;
        this.message = message;
    }

    /**
     * Gets the type.
     *
     * @return the type
     */
    public EventType getType() {
        return type;
    }

    /**
     * Gets the source.
     *
     * @return the source
     */
    public Object getSource() {
        return source;
    }

    /**
     * Gets the message.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }
}
