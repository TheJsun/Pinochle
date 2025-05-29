import ch.aplu.jcardgame.Hand;

public interface BiddingStrategy {
    public int getBid(Hand hand, int currBid, MeldFactory meldFactory, boolean meldsAdditional);
}
