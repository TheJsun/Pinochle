
import ch.aplu.jcardgame.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class SmartTrickingStrategy implements TrickingStrategy {
    private Deck playingDeck;
    private Hand remainingCards;
    private Hand ownHand;
    private Card lastPlayedCard;
    private Suit trumpSuit;
    private Map<Rank, Integer> rankPriorityMap;
    private Map<Rank, Integer> trickWinningRankMap;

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
        this.lastPlayedCard = null;
        this.rankPriorityMap = new HashMap<>();
        // Initialize rank priority map
        rankPriorityMap.put(Rank.NINE, 0);
        rankPriorityMap.put(Rank.TEN,10);
        rankPriorityMap.put(Rank.JACK, 2);
        rankPriorityMap.put(Rank.QUEEN, 3);
        rankPriorityMap.put(Rank.KING, 4);
        rankPriorityMap.put(Rank.ACE, 11);

        this.trickWinningRankMap = new HashMap<>();
        trickWinningRankMap.put(Rank.NINE, 1);
        trickWinningRankMap.put(Rank.JACK, 2);
        trickWinningRankMap.put(Rank.QUEEN, 3);
        trickWinningRankMap.put(Rank.KING, 4);
        trickWinningRankMap.put(Rank.TEN, 5);  // 10 beats King
        trickWinningRankMap.put(Rank.ACE, 6);  // Ace is highest
    }

    @Override
    public Card getOptimalCard() {
        ownHand.sort(Hand.SortType.RANKPRIORITY, true);

        if (lastPlayedCard == null) {
            System.out.println("no last card");
            return getLeadingCard();
        } else {
            System.out.println("last card: " + lastPlayedCard);
            return getFollowingCard();
        }
    }

    private Card getLeadingCard() {
        // lead with lowest card
        Card lowestNonTrump = null;
        for (Card card: ownHand.getCardList()) {
            if (card.getSuit() != trumpSuit) {
                if (lowestNonTrump == null || getCardValue(card) < getCardValue(lowestNonTrump)) {
                    lowestNonTrump = card;
                }
            }
        }

        if (lowestNonTrump != null) {
            return lowestNonTrump;
        }

        return getLowestCard(ownHand.getCardList());
    }

    private Card getFollowingCard() {
        Suit leadSuit = (Suit) lastPlayedCard.getSuit();
        Rank leadRank = (Rank) lastPlayedCard.getRank();

        List<Card> sameSuitCards = new ArrayList<>();
        for (Card card: ownHand.getCardList()) {
            if (card.getSuit() == leadSuit) {
                sameSuitCards.add(card);
            }
        }

        if (!sameSuitCards.isEmpty()) {
            List<Card> winningCards = new ArrayList<>();
            for (Card card: sameSuitCards) {
                if (trickWinningRankMap.get(card.getRank()) > trickWinningRankMap.get(leadRank)) {
                    winningCards.add(card);
                }
            }

            if (!winningCards.isEmpty()) {
                // Play the lowest winning card
                return getLowestWinningCard(winningCards);
            }
        }

        return getTrumpOrDumpCard();
    }

    private Card getTrumpOrDumpCard() {
        int trickValue = getCardValue(lastPlayedCard);

        List<Card> trumpCards = new ArrayList<>();
        List<Card> nonTrumpCards = new ArrayList<>();

        for (Card card : ownHand.getCardList()) {
            if (card.getSuit() == trumpSuit) {
                trumpCards.add(card);
            } else {
                nonTrumpCards.add(card);
            }
        }

        // If trick is valuable, try to win with trump
        if (trickValue >= 10 && !trumpCards.isEmpty()) {
            return getLowestCard(trumpCards);
        }

        // Otherwise, dump lowest non-trump card
        if (!nonTrumpCards.isEmpty()) {
            return getLowestCard(nonTrumpCards);
        } else {
            return getLowestCard(trumpCards);
        }
    }

    private Card getLowestWinningCard(List<Card> cards) {
        if (cards.isEmpty()) return null;

        Card lowest = cards.get(0);
        for (Card card: cards) {
            if (trickWinningRankMap.get(card.getRank()) < trickWinningRankMap.get(lowest.getRank())) {
                lowest = card;
            }
        }

        return lowest;
    }

    private int getCardValue(Card card) {
        Rank rank = (Rank) card.getRank();
        Suit suit = (Suit) card.getSuit();

        // Special case: Trump 9 is worth 10 points
        if (rank == Rank.NINE && suit == trumpSuit) {
            return 10;
        }

        // Regular point values
        return rankPriorityMap.get(rank);
    }

    private Card getLowestCard(List<Card> cards) {
        if (cards.isEmpty()) return null;

        Card lowest = cards.get(0);
        for (Card card : cards) {
            // Use card value comparison instead of rank priority for trump 9
            if (getCardValue(card) < getCardValue(lowest)) {
                lowest = card;
            }
        }
        return lowest;
    }

    public void setLastPlayedCard(Card card) {
        this.lastPlayedCard = card;
    }

    public void unsetLastPlayedCard() {
        this.lastPlayedCard = null;
    }
}
