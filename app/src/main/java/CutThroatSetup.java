import ch.aplu.jcardgame.Hand;
import ch.aplu.jcardgame.Card;
import java.util.List;

public class CutThroatSetup {
    protected Hand hand;
    protected List<Card> handList;
    protected String trumpSuit;
    protected int finalHandSize;
    private DiscardStrategy discardCard;

    public CutThroatSetup(Hand hand, List<Card> handList, String trumpSuit, int finalHandSize, DiscardStrategy discardCard) {
        this.hand = hand;
        this.handList = handList;
        this.trumpSuit = trumpSuit;
        this.finalHandSize = finalHandSize;
        this.discardCard = discardCard;
    }

    public final void playOut() {
        int cardsToDiscard = hand.getNumberOfCards() - finalHandSize;
        List<Card> toDiscard = discardCard.chooseDiscardCards(handList, trumpSuit, cardsToDiscard);

        for (Card card : toDiscard) {
            card.removeFromHand(true);
        }
    }

}
