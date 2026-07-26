public class User {
    private String username;
    private String password;
    private String role;
    private Workshop workshop;

    public User(String username, String password, String role, Workshop workshop) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.workshop = workshop;
    }

    public Workshop getWorkshop() {
        return workshop;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    // Setters
    public void setWorkshop(Workshop workshop) {
        this.workshop = workshop;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
