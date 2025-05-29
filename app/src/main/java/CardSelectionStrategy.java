import ch.aplu.jcardgame.Card;
import ch.aplu.jcardgame.Hand;
import java.util.List;


public interface CardSelectionStrategy {
    Card chooseCard(List<Card> cardList, String trumpSuit);
}
