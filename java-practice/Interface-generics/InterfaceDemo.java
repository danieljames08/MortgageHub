// ===== 1. CREATE the contract (interface) =====
interface FeeCalculator {
    long calculateFee(long loanAmount);          // INPUT: amount, OUTPUT: fee

    default String describe(long loanAmount) {   // ready-made method, uses the abstract one
        return getClass().getSimpleName() + " -> fee " + calculateFee(loanAmount);
    }
}

// ===== 2. IMPLEMENT the contract (two unrelated classes) =====
class FlatFee implements FeeCalculator {
    // public long calculateFee(long loanAmount) {  // abstract method not found override method from fee calculator
    //     return 500;                              // same fee for any amount
    // }
}

class PercentFee implements FeeCalculator {
    public long calculateFee(long loanAmount) {
        return Math.max(1000, loanAmount / 100); // 1%, minimum 1000
    }
}

class TieredFee implements FeeCalculator {
    public long calculateFee(long loanAmount) {
        return loanAmount > 1000000 ? 2000 : 0;
    }
}

// ===== 3. USE the contract: this class depends only on the interface =====
class LoanService {
    private final FeeCalculator calculator;      // any FeeCalculator works here

    LoanService(FeeCalculator calculator) {      // INPUT: whichever calculator you give it
        this.calculator = calculator;
    }

    String quote(long amount) {                  // OUTPUT: a text quote
        return "Amount " + amount + ", fee " + calculator.calculateFee(amount);
    }
}

// ===== 4. CALL everything =====
public class InterfaceDemo {
    public static void main(String[] args) {
        FeeCalculator flat = new FlatFee();          // variable type = interface
        FeeCalculator percent = new PercentFee();
        FeeCalculator tiered = new TieredFee();

        System.out.println(flat.calculateFee(4_000_000));
        System.out.println(percent.calculateFee(4_000_000));
        System.out.println(percent.describe(30_000)); // default method
        System.out.println(tiered.calculateFee(50_00_000));

        LoanService preApprovalDesk = new LoanService(flat);
        LoanService fullAppDesk = new LoanService(percent);
        System.out.println(preApprovalDesk.quote(2_500_000));
        System.out.println(fullAppDesk.quote(2_500_000));
    }
}