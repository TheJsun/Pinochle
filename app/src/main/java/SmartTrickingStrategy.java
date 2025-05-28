
import ch.aplu.jcardgame.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SmartTrickingStrategy implements TrickingStrategy {
    private Deck playingDeck;
    private Hand remainingCards;

    public SmartTrickingStrategy(Hand ownHand) {
        this.playingDeck = new Deck(Suit.values(), Rank.values(), "cover");
        this.remainingCards = playingDeck.toHand(false);
        for (Card card : ownHand.getCardList()) {
            remainingCards.remove(card, false);
        }
        System.out.println("Remaining cards: " + remainingCards.getCardList());
    }

    @Override
    public Card getOptimalCard(Hand ownHand) {
        return new Card(playingDeck, 0);
    }
}
