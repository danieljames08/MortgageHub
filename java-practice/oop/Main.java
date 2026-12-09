import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Lead lead = new Lead("Anita", "9876543210");
        PreApproval preapp = new PreApproval("sherly", 500000);
        preapp.submit();
        try {
            preapp.submit();
        } catch (IllegalStateException e) {
            System.out.println("Blocked: " + e.getMessage());
        }
        // POLYMORPHISM: one list typed as the parent, holding different child objects.
        List<Application> applications = new ArrayList<>();
        System.out.println(Lead.isValidPhone("9876543210"));
        applications.add(lead.toPreApproval(2_500_000));
        applications.add(new FullApplication("Ravi", 4_000_000));
        applications.add(new FullApplication("Meena", 30_000));
        applications.add(new TopupApplication("Danny", 100000));
        applications.add(preapp);
        System.out.println(Application.getCount());
        // System.out.println(applications);
        for (Application a : applications) {
            // Same call; each object runs its own processingFee().
            System.out.println(a.describe() + " | fee = " + a.processingFee());
        }
        System.out.println(Application.getCount());
    }
}