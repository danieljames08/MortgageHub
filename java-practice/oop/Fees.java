import java.util.List;
public class Fees{
    public static long totalFees(List<? extends Application> apps) {
        long total = 0;
        for (Application a : apps) total += a.processingFee();   // allowed because T is an Application
        return total;
    }
}

