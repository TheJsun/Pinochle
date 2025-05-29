
/*
import ch.aplu.jcardgame.Card;
import java.util.List;
import java.util.*;
import ch.aplu.jcardgame.Hand;


public class ComputerCutThroatSetup extends AutoCutThroatSetup {
    public ComputerCutThroatSetup(Hand hand, String trumpSuit, int finalHandSize) {
        super(hand, trumpSuit, 12, new ComputerExtraCardChooser(), new ComputerCardDiscardStrategy());

    }

    protected void selectExtraCard() {
        // Computer picks one of two visible cards
        System.out.println("Computer selects card programmatically.");
        // Add logic if needed
    }

    protected void discardExtraCards() {
        int cardsToDiscard = hand.getNumberOfCards() - finalHandSize;

        HashMap<String, List<Card>> cardsBySuit = new HashMap<>();
        for (Card card : hand.getCardList()) {
            String suit = ((Suit) card.getSuit()).getSuitShortHand();
            cardsBySuit.putIfAbsent(suit, new ArrayList<>());
            cardsBySuit.get(suit).add(card);
        }

        while (cardsToDiscard > 0) {
            String discardSuit = null;
            int min = Integer.MAX_VALUE;

            for (String suit : cardsBySuit.keySet()) {
                if (!suit.equals(trumpSuit) && cardsBySuit.get(suit).size() < min && !cardsBySuit.get(suit).isEmpty()) {
                    min = cardsBySuit.get(suit).size();
                    discardSuit = suit;
                }
            }

            if (discardSuit != null && !cardsBySuit.get(discardSuit).isEmpty()) {
                Card toRemove = cardsBySuit.get(discardSuit).get(0);
                toRemove.removeFromHand(true);
                cardsBySuit.get(discardSuit).remove(toRemove);
                cardsToDiscard--;
            }
        }
    }
}


 */