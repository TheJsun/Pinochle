import ch.aplu.jcardgame.Hand;
import java.util.*;

public class NaiveBiddingStrategy implements BiddingStrategy{
    private final List<Integer> autoBids;
    private int autoBidIndex = 0;
    boolean isAuto = false;
    public NaiveBiddingStrategy(List<Integer> autoBids, boolean isAuto) {
        this.autoBids = autoBids != null ? autoBids : new ArrayList<>();
        this.isAuto = isAuto;
    }
    public int getBid(Hand hand, int currBid, MeldFactory meldFactory, boolean meldsAdditional){
        int bidValue;
        if (isAuto && autoBids != null && autoBidIndex < autoBids.size()) {
            bidValue = autoBids.get(autoBidIndex);
            autoBidIndex++;
        } else {
            Random random = new Random();
            int randomBidBase = random.nextInt(3);
            bidValue = randomBidBase * 10;
        }

        return bidValue;
    }
}
