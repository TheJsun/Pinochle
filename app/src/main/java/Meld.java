import java.util.*;
public class Meld {
    private final String name;
    private final List<String> cards;
    private final int points;

    public Meld(String name, List<String> cards, int points) {
        this.name = name;
        this.cards = cards;
        this.points = points;
    }

    public String getName() { return name; }
    public List<String> getCards() { return cards; }
    public int getPoints() { return points; }
}
