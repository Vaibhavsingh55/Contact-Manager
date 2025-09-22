// Contact.java
import java.util.UUID;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Contact model class.
 * Includes simple validation and TSV serialization helpers.
 */
public class Contact {
    private final String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String company;
    private String notes;

    // Separator for file serialization (tab-separated)
    private static final String SEP = "\t";

    // Simple validation regexes (good for basic checks)
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[0-9+\\-() ]{6,20}$");

    // Full constructor (if id passed, we use it; otherwise generate UUID)
    public Contact(String id, String firstName, String lastName,
                   String email, String phone, String address,
                   String company, String notes) {
        this.id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        this.firstName = safe(firstName);
        this.lastName = safe(lastName);
        this.email = safe(email);
        this.phone = safe(phone);
        this.address = safe(address);
        this.company = safe(company);
        this.notes = safe(notes);
    }

    // Convenience constructor (new Contact, id auto-generated)
    public Contact(String firstName, String lastName,
                   String email, String phone, String address,
                   String company, String notes) {
        this(null, firstName, lastName, email, phone, address, company, notes);
    }

    // Minimal convenience constructor
    public Contact(String firstName, String phone) {
        this(firstName, "", "", phone, "", "", "");
    }

    // Ensure stored strings don't contain tabs/newlines (helps TSV/CSV)
    private static String safe(String s) {
        if (s == null) return "";
        return s.replace("\t", " ").replace("\n", " ").trim();
    }

    // ---------- Getters ----------
    public String getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getCompany() { return company; }
    public String getNotes() { return notes; }

    // ---------- Setters ----------
    public void setFirstName(String firstName) { this.firstName = safe(firstName); }
    public void setLastName(String lastName) { this.lastName = safe(lastName); }
    public void setEmail(String email) { this.email = safe(email); }
    public void setPhone(String phone) { this.phone = safe(phone); }
    public void setAddress(String address) { this.address = safe(address); }
    public void setCompany(String company) { this.company = safe(company); }
    public void setNotes(String notes) { this.notes = safe(notes); }

    // ---------- Utility ----------
    public String getFullName() {
        String f = (firstName == null ? "" : firstName);
        String l = (lastName == null ? "" : lastName);
        return (f + " " + l).trim();
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s) — %s / %s",
                firstName, lastName, id, phone, email);
    }

    // ---------- Validation helpers ----------
    public boolean hasValidEmail() {
        return email != null && !email.isBlank() && EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean hasValidPhone() {
        return phone != null && !phone.isBlank() && PHONE_PATTERN.matcher(phone).matches();
    }

    // ---------- Serialization helpers (TSV) ----------
    // Convert to a single TSV line for file storage
    public String toLine() {
        return String.join(SEP,
                id,
                firstName,
                lastName,
                email,
                phone,
                address,
                company,
                notes
        );
    }

    // Parse a line produced by toLine() (tolerant of missing columns)
    public static Contact fromLine(String line) {
        if (line == null) return null;
        String[] parts = line.split("\t", -1); // -1 keeps trailing empty fields
        String id = parts.length > 0 ? parts[0] : "";
        String firstName = parts.length > 1 ? parts[1] : "";
        String lastName = parts.length > 2 ? parts[2] : "";
        String email = parts.length > 3 ? parts[3] : "";
        String phone = parts.length > 4 ? parts[4] : "";
        String address = parts.length > 5 ? parts[5] : "";
        String company = parts.length > 6 ? parts[6] : "";
        String notes = parts.length > 7 ? parts[7] : "";
        return new Contact(id, firstName, lastName, email, phone, address, company, notes);
    }

    // ---------- Equals/hashCode (use id as identity) ----------
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contact)) return false;
        Contact other = (Contact) o;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
