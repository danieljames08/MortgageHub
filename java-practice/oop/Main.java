import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Lead lead = new Lead("Anita", "9876543210");
        PreApproval preapp = new PreApproval("sherly", 500000);
        Submittable newApp = new FullApplication("subish", 80000);
        try {
            preapp.submit();
        } catch (IllegalStateException e) {
            System.out.println("Blocked: " + e.getMessage());
        }
         try {
            newApp.submit();
        } catch (IllegalStateException e) {
            System.out.println("Blocked: " + e.getMessage());
        }
        System.out.println("is application submitted " + newApp.isSubmitted());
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

        Repository<Application, String> repo = new InMemoryRepository<>();
        repo.save("A1", new PreApproval("Sharon", 1000));
        repo.save("A2", new FullApplication("Ronald", 2000));
        repo.save("A3", lead.toPreApproval(17000));

        System.out.println("repo count " + repo.count());
        System.out.println("repo exists by A2 " + repo.existsById("A2"));
        System.out.println("repo exists by X9 " + repo.existsById("X9"));

        Repository<Lead, String> leadRepo = new InMemoryRepository<>();

        leadRepo.save("L1", new Lead("mary","9999999999"));

        System.out.println("Total fee: " + Fees.totalFees(repo.findAll()));


        for (Application a : applications) {
            // Same call; each object runs its own processingFee().
            System.out.println(a.describe() + " | fee = " + a.processingFee());
        }
        System.out.println(Application.getCount());
    }
}