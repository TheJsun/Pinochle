import ch.aplu.jcardgame.Card;
import java.util.*;



public class FewestSuitDiscardStrategy implements DiscardStrategy {

    public List<Card> chooseDiscardCards(List<Card> currentHand, String trumpSuit, int numberToDiscard) {
        Map<String, List<Card>> cardsBySuit = new HashMap<>();

        for (Card card : currentHand) {
            String suit = ((Suit) card.getSuit()).getSuitShortHand();
            cardsBySuit.computeIfAbsent(suit, k -> new ArrayList<>()).add(card);
        }

        List<Card> toDiscard = new ArrayList<>();

        while (toDiscard.size() < numberToDiscard) {
            String discardSuit = null;
            int minSize = Integer.MAX_VALUE;

            for (String suit : cardsBySuit.keySet()) {
                if (!suit.equals(trumpSuit) && !cardsBySuit.get(suit).isEmpty()) {
                    int size = cardsBySuit.get(suit).size();
                    if (size < minSize) {
                        discardSuit = suit;
                        minSize = size;
                    }
                }
            }
            if (discardSuit == null) break;
            Card cardToDiscard = cardsBySuit.get(discardSuit).remove(0);
            toDiscard.add(cardToDiscard);
        }

        return toDiscard;
    }
}
