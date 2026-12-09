// ENCAPSULATION: fields are private; the only way in is the constructor, which validates.
public class Lead {
    private final String name;
    private final String phone;

    public Lead(String name, String phone) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("phone must be 10 digits");
        }
        this.name = name.trim();
        this.phone = phone;
    }

    public static boolean isValidPhone(String p) { 
        return p.matches("\\d{10}"); 
    }

    public String getName()  { return name; }
    public String getPhone() { return phone; }

    // A lead converts into a pre-approval; the new object is built from the lead's data.
    public PreApproval toPreApproval(long amount) {
        return new PreApproval(name, amount);
    }
}