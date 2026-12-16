// ABSTRACTION: describes what every application has; subclasses supply the fee rule.
public abstract class Application implements Submittable, Auditable{
    private final String applicantName;
    private long loanAmount;                 // whole rupees, to keep this lesson simple
    private String status = "DRAFT";         // only changed through submit()
    private static int count = 0;

    protected Application(String applicantName, long loanAmount) {
        if (applicantName == null || applicantName.isBlank()) {
            throw new IllegalArgumentException("applicant name is required");
        }
        this.applicantName = applicantName.trim();
        setLoanAmount(loanAmount);           // reuse the validation
        count++;
    }

    public String getApplicantName() { return applicantName; }
    public long getLoanAmount()      { return loanAmount; }
    public String getStatus()        { return status; }
    public static int getCount()         { return count; }

    public void setLoanAmount(long loanAmount) {
        if (loanAmount <= 0) {
            throw new IllegalArgumentException("loan amount must be positive");
        }
        this.loanAmount = loanAmount;
    }

    // Abstract: no body here. Every concrete subclass MUST provide one.
    public abstract long processingFee();

    public String describe() {
        return getClass().getSimpleName() + " for " + applicantName
                + ", amount " + loanAmount + ", status " + status;
    }

    public void submit(){
        if (!this.status.equals("SUBMITTED")){
            this.status = "SUBMITTED";
        } else {
            throw new IllegalStateException("Blocked: Cannot submit from status SUBMITTED");
        }
    }

    public String auditLabel(){
        return getClass().getSimpleName() + ":" + applicantName;
    }

//     @Override
// public String toString() {
//     return describe();
// }
}