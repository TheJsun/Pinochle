import ch.aplu.jcardgame.Card;

import java.util.*;
public class MeldChecker {
    List<Meld> allMelds;

    public MeldChecker(MeldFactory meldFactory){
        this.allMelds = meldFactory.getAllMelds();

        //sort melds in decreasing score order
        allMelds.sort((a, b) -> -a.getPoints() + b.getPoints());
    }

    public int calculateMeldingScore(List<Card> list) {
        int score = 0;
        boolean ifCommonMarriageFound = false;

        for (Meld meld: allMelds){

            List<String> cardsToRemove;
            if (!meld.getName().startsWith("Common Marriage")|| !ifCommonMarriageFound){
                if (checkCardInList(list, meld.getCards())) {
                    cardsToRemove = meld.getCards();
                    score += meld.getPoints();
                    list = removeCardFromList(list, cardsToRemove);
                    //System.out.println(meld.getName());

                    //only count common marriage once if found
                    if (meld.getName().startsWith("Common Marriage")){
                        ifCommonMarriageFound = true;
                    }

                }
            }

        }

        return score;
    }

    private boolean checkCardInList(List<Card> cardList, List<String> cardsToCheck) {
        ArrayList<String> cardsToRemove = new ArrayList<>(cardsToCheck);
        for (Card card : cardList) {
            String cardName = getCardName(card);
            cardsToRemove.remove(cardName);
        }
        return cardsToRemove.isEmpty();
    }

    private List<Card> removeCardFromList(List<Card> cardList, List<String> cardsToRemove) {
        List<Card> newCardList = new ArrayList<>();
        List<String> newCardsToRemove = new ArrayList<>(cardsToRemove);
        for (Card card : cardList) {
            String cardName = getCardName(card);
            if (newCardsToRemove.contains(cardName)) {
                newCardsToRemove.remove(cardName);
            } else {
                newCardList.add(card);
            }
        }
        return newCardList;
    }

    private String getCardName(Card card) {
        Suit suit = (Suit) card.getSuit();
        Rank rank = (Rank) card.getRank();
        return rank.getRankCardValue() + suit.getSuitShortHand();
    }

}
