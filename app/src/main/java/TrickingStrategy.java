import ch.aplu.jcardgame.Card;
import ch.aplu.jcardgame.Hand;

public interface TrickingStrategy {
    public Card getOptimalCard(Hand ownHand);
}
