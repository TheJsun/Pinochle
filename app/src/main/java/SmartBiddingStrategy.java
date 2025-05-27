import ch.aplu.jcardgame.Card;
import ch.aplu.jcardgame.Hand;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SmartBiddingStrategy implements BiddingStrategy{
    @Override
    public int getBid(Hand hand, int currentBid, MeldFactory meldFactory, boolean meldsAdditional){
        int bidValue = 0;
        List<Card> computerCardHand = hand.getCardList();

        //count how many cards per suit
        int maxNumCardPerSuit = 0;
        String majoritySuit = ((Suit) computerCardHand.get(0).getSuit()).getSuitShortHand();
        HashMap<String, List<Card>> cardsBySuit = new HashMap<>();

        for (Card card : computerCardHand) {
            String suit = ((Suit) card.getSuit()).getSuitShortHand();
            cardsBySuit.putIfAbsent(suit, new ArrayList<>());
            cardsBySuit.get(suit).add(card);
        }

        for (String suit : cardsBySuit.keySet()) {
            if (cardsBySuit.get(suit).size() > maxNumCardPerSuit) {
                maxNumCardPerSuit = cardsBySuit.get(suit).size();
                majoritySuit = suit;
            }
        }

        //raise by 20 if more than 5 in same suit
        if (maxNumCardPerSuit >= 6) {
            bidValue += 20;
        } else {
            bidValue += 10;
        }

        //total card val of majority suit
        int totalCardVal = 0;
        if (cardsBySuit.containsKey(majoritySuit)) {
            for (Card card : cardsBySuit.get(majoritySuit)) {
                totalCardVal += scoreCardForBid(card, majoritySuit);
            }
        }

        int maxNumHighCardPerSuit = 0;
        String highCardSuit = ((Suit) computerCardHand.get(0).getSuit()).getSuitShortHand();
        //count no. cards with ace, 10, king per suit
        Map<String, Integer> highCardCountBySuit = new HashMap<>();
        for (String suit : cardsBySuit.keySet()) {
            for (Card c : cardsBySuit.get(suit)) {
                if (((Rank) c.getRank()).getRankCardValue() == Rank.ACE.getRankCardValue() || ((Rank) c.getRank()).getRankCardValue() == Rank.TEN.getRankCardValue()
                        || ((Rank) c.getRank()).getRankCardValue() == Rank.KING.getRankCardValue()) {
                    highCardCountBySuit.put(suit, highCardCountBySuit.getOrDefault(suit, 0) + 1);

                    if (highCardCountBySuit.get(suit) > maxNumHighCardPerSuit) {
                        maxNumHighCardPerSuit = highCardCountBySuit.get(suit);
                        highCardSuit = suit;
                    }
                }
            }
        }

        int totalValHighCard = 0;
        if (cardsBySuit.containsKey(highCardSuit)){
            for (Card card : cardsBySuit.get(highCardSuit)) {
                totalValHighCard += scoreCardForBid(card, majoritySuit);
            }
        }

        //compute meld score
        meldFactory.resetFactory();
        meldFactory.produceAllMelds(majoritySuit, meldsAdditional);
        MeldChecker meldChecker = new MeldChecker(meldFactory);
        int meldScore = meldChecker.calculateMeldingScore(hand.getCardList());

        if (currentBid == 0) {
            //computer takes first bid, bid meld score
            return meldScore;
        } else {
            //check if bid should be made
            if (currentBid + bidValue < meldScore + Math.max(totalValHighCard, totalCardVal)) {
                return currentBid + bidValue;
            } else {
                return currentBid;
            }
        }
    }

    private int scoreCardForBid(Card card, String trumpSuitBid){
        Rank rank = (Rank) card.getRank();
        Suit suit = (Suit) card.getSuit();
        boolean isNineCard = rank.getRankCardValue() == Rank.NINE.getRankCardValue();
        boolean isTrumpCard = suit.getSuitShortHand().equals(trumpSuitBid);
        if (isNineCard && isTrumpCard) {
            return Rank.NINE_TRUMP;
        } else {
            return rank.getScoreValue();
        }
    }
}
