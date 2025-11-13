package theater;

/**
 * Represents a play with a name and a type.
 *
 * <p>Both fields must not be null.
 */
public class Play {

    private final String name;
    private final String type;

    /**
     * Constructs a Play.
     *
     * @param name the name of the play (must not be null)
     * @param type the type/genre of the play (must not be null)
     */

    public Play(String name, String type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Returns the name of the play.
     *
     * @return the name (never null)
     */
    public String getName() {
        return name;
    }
    /**
     * Returns the type of the play.
     *
     * @return the type (never null)
     */

    public String getType() {
        return type;
    }
}
