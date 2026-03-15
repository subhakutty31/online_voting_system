/* ===================== USER & ADMIN ===================== */
abstract class User {
    String role;
    public User(String role) {
        this.role = role;
    }
}

class Admin extends User {

    private static final String RESULT_PIN = "9876";

    public Admin() {
        super("ADMIN");
    }

    public boolean viewResults(String pin) {
        return RESULT_PIN.equals(pin);
    }
}
