
import ch.aplu.jcardgame.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class RandomTrickingStrategy implements TrickingStrategy {
    private Deck playingDeck;
    private Hand remainingCards;
    private Hand ownHand;
    private Card lastPlayedCard;
    private Suit trumpSuit;
    private Map<Rank, Integer> rankPriorityMap;
    private Map<Rank, Integer> trickWinningRankMap;

    public RandomTrickingStrategy(Hand ownHand, String trumpSuit) {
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
            return getLeadingCard();
        } else {
            return getFollowingCard();
        }
    }

    private Card getLeadingCard() {
        // Randomly select a card from the own hand
        List<Card> playableCards = new ArrayList<>(ownHand.getCardList());
        if (playableCards.isEmpty()) {
            return null; // No cards to play
        }
        Random random = new Random();
        return playableCards.get(random.nextInt(playableCards.size()));
    }

    private Card getFollowingCard() {
        // Randomly select a card from the own hand
        Random random = new Random();
        List<Card> playableCards = new ArrayList<>();
        for (Card card:ownHand.getCardList()) {
            // if the card is of the same suit as the last played card and higher than it
            if (card.getSuit() == lastPlayedCard.getSuit() && 
                trickWinningRankMap.get(card.getRank()) > trickWinningRankMap.get(lastPlayedCard.getRank())) {
                playableCards.add(card);
            }
        }
        if (playableCards.isEmpty()) {
            // If no playable cards, get a trump card
            for (Card card : ownHand.getCardList()) {
                if (card.getSuit() == trumpSuit) {
                    playableCards.add(card);
                }
            }
        } else {
            return playableCards.get(random.nextInt(playableCards.size()));
        }
        if (playableCards.isEmpty()) {
            // If still no playable cards, return a random card
            playableCards = new ArrayList<>(ownHand.getCardList());
        } else {
            return playableCards.get(random.nextInt(playableCards.size()));
        }
        return playableCards.get(random.nextInt(playableCards.size()));
    }

    @Override
    public void setLastPlayedCard(Card lastPlayedCard) {
        this.lastPlayedCard = lastPlayedCard;
    }
}
