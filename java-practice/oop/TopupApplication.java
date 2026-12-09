public class TopupApplication extends Application{

    public TopupApplication(String applicantName, long loanAmount){
        super(applicantName, loanAmount);
    }

    @Override
    public long processingFee(){
        return Math.max(750, getLoanAmount()/200);
    }
}