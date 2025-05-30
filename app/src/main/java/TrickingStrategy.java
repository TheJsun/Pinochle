import ch.aplu.jcardgame.Card;
import ch.aplu.jcardgame.Hand;

public interface TrickingStrategy {
    public Card getOptimalCard();
    public void setLastPlayedCard(Card lastPlayedCard);
}
