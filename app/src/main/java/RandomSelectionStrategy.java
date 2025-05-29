import ch.aplu.jcardgame.Card;
import ch.aplu.jcardgame.Hand;
import java.util.List;
import java.util.Random;

public class RandomSelectionStrategy implements CardSelectionStrategy{
    public Card chooseCard(List<Card> cardList, String trumpSuit) {
        Random rand = new Random();
        return cardList.get(rand.nextInt(cardList.size()));
    }
}
