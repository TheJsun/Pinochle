import java.util.*;
public class MeldFactory {
    private static final MeldFactory instance = new MeldFactory();
    private List<Meld> allMelds;
    public MeldFactory() {
        allMelds = new ArrayList<>();
    }

    //singleton
    public static MeldFactory getInstance() {
        return instance;
    }

    public void produceAllMelds(String trumpSuit, boolean meldsAdditional){
        //original melds

        List<String> run = getTenToAceCards(trumpSuit);
        allMelds.add(new Meld("Ten to Ace Run", run, 150));

        List<String> runExtraKing = new ArrayList<>(run);
        runExtraKing.add(Rank.KING.getRankCardValue() + trumpSuit);
        allMelds.add(new Meld("Ace Run Extra King", runExtraKing, 190));

        List<String> runExtraQueen = new ArrayList<>(run);
        runExtraQueen.add(Rank.QUEEN.getRankCardValue() + trumpSuit);
        allMelds.add(new Meld("Ace Run Extra Queen", runExtraQueen, 190));

        List<String> royalMarriage = Arrays.asList(
                Rank.QUEEN.getRankCardValue() + trumpSuit,
                Rank.KING.getRankCardValue() + trumpSuit);
        allMelds.add(new Meld("Royal Marriage", royalMarriage, 40));

        //additional melds
        if (meldsAdditional){
            List<String> nineTrump = new ArrayList<>();
            nineTrump.add(Rank.NINE.getRankCardValue() + trumpSuit);
            allMelds.add(new Meld("9 Trump", nineTrump, 10));

            List<String> runRoyalMarriage = new ArrayList<>(run);
            runRoyalMarriage.add(Rank.QUEEN.getRankCardValue() + trumpSuit);
            runRoyalMarriage.add(Rank.KING.getRankCardValue() + trumpSuit);
            allMelds.add(new Meld("Ace Run Royal Marriage", runRoyalMarriage, 230));

            List<String> doubleRun = new ArrayList<>(run);
            doubleRun.addAll(run);
            allMelds.add(new Meld("Double Run", doubleRun, 1500));

            for (Suit suit : Suit.values()) {
                if (!suit.getSuitShortHand().equals(trumpSuit)) {
                    List<String> commonMarriage = Arrays.asList(
                            Rank.QUEEN.getRankCardValue() + suit.getSuitShortHand(),
                            Rank.KING.getRankCardValue() + suit.getSuitShortHand());
                    //3 common marriage melds
                    allMelds.add(new Meld("Common Marriage " + suit.getSuitShortHand(), commonMarriage, 20));
                }
            }

            List<String> doublePino = Arrays.asList(
                    Rank.JACK.getRankCardValue() + Suit.DIAMONDS.getSuitShortHand(),
                    Rank.JACK.getRankCardValue() + Suit.DIAMONDS.getSuitShortHand(),
                    Rank.QUEEN.getRankCardValue() + Suit.SPADES.getSuitShortHand(),
                    Rank.QUEEN.getRankCardValue() + Suit.SPADES.getSuitShortHand()
            );
            allMelds.add(new Meld("Double Pinochle", doublePino, 300));

            List<String> acesAround = new ArrayList<>();
            for (Suit suit : Suit.values()) {
                acesAround.add(Rank.ACE.getRankCardValue() + suit.getSuitShortHand());
            }
            allMelds.add(new Meld("Aces Around", acesAround, 100));

            List<String> jacksAbound = new ArrayList<>();
            for (Suit suit : Suit.values()) {
                jacksAbound.add(Rank.JACK.getRankCardValue() + suit.getSuitShortHand());
                jacksAbound.add(Rank.JACK.getRankCardValue() + suit.getSuitShortHand());
            }
            allMelds.add(new Meld("Jacks Abound", jacksAbound, 400));
        }


    }

    private List<String> getTenToAceCards(String trumpSuit) {
        return Arrays.asList(
                Rank.ACE.getRankCardValue() + trumpSuit,
                Rank.JACK.getRankCardValue() + trumpSuit,
                Rank.QUEEN.getRankCardValue() + trumpSuit,
                Rank.KING.getRankCardValue() + trumpSuit,
                Rank.TEN.getRankCardValue() + trumpSuit);
    }

    public List<Meld> getAllMelds(){
        return allMelds;
    }

    public void resetFactory(){
        this.allMelds = new ArrayList<>();
    }




}
