package week1.day2;

public class User {
    // fields
    private int id;
    private String name;
    private String email;
    private String role;
    private String password;
    private boolean isActive;

    // constructor
    public User(int id, String name, String email, String role, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.password = password;
        this.isActive = true;
    }

    // getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public boolean isActive() { return isActive; }

    // setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(String role) { this.role = role; }
    public void setActive(boolean isActive) { this.isActive = isActive; }

    public void deactivate() {
        this.isActive = false;
        System.out.println(name + " has been deactivated");
    }

    public boolean hasRole(String role) {
        return this.role.equalsIgnoreCase(role);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
