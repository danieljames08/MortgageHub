// INHERITANCE: PreApproval IS-A Application.
public class PreApproval extends Application {

    public PreApproval(String applicantName, long loanAmount) {
        super(applicantName, loanAmount);    // must call the parent constructor
    }

    @Override
    public long processingFee() {
        return 500;                          // flat fee
    }
}