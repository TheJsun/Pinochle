
import ch.aplu.jcardgame.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SmartTrickingStrategy implements TrickingStrategy {
    private Deck playingDeck;
    private Hand remainingCards;
    private Hand ownHand;
    private Hand playingArea;
    private Suit trumpSuit;

    public SmartTrickingStrategy(Hand ownHand, String trumpSuit) {
        this.playingDeck = new Deck(Suit.values(), Rank.values(), "cover");
        this.remainingCards = playingDeck.toHand(false);
        // setting all available cards
        for (Card card : ownHand.getCardList()) {
            remainingCards.remove(card, false);
        }
        this.ownHand = ownHand;
        // setting trump suit
        for (Suit suit : Suit.values()) {
            if (suit.getSuitShortHand().equals(trumpSuit)) {
                this.trumpSuit = suit;
                break;
            }
        }
    }

    @Override
    public Card getOptimalCard() {
        // sort ownhand by rank
        ownHand.sort(Hand.SortType.RANKPRIORITY, true);
        for (Card card : ownHand.getCardList()) {
            System.out.println(card.getRank() + " " + card.getSuit() + " " + card);
        }
        // if (playingArea.getCardList().isEmpty()) {
        //     // get lowest card from own hand that is above a jack and not in the trump suit
            
        // }
        return new Card(playingDeck, Suit.HEARTS, Rank.ACE); // Placeholder logic
    }

    public void updateRemainingCards(Card playedCard) {
        remainingCards.remove(playedCard, false);
        if (playingArea.getCardList().isEmpty()) {
            playingArea.insert(playedCard, false);
        }
    }
}
