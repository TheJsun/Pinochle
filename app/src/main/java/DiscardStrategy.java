import ch.aplu.jcardgame.Card;
import java.util.List;

public interface DiscardStrategy {
    List<Card> chooseDiscardCards(List<Card> Hand, String trumpSuit, int numberToDiscard);
}
