public class FullApplication extends Application {

    public FullApplication(String applicantName, long loanAmount) {
        super(applicantName, loanAmount);
    }

    // 1% of the amount, minimum 1000
    @Override
    public long processingFee() {
        return Math.max(1000, getLoanAmount() / 100);
    }

    @Override
    public String describe() {
        return super.describe() + ", fee " + processingFee();   // reuse the parent's text
    }
}