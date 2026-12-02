package dungnt.entity;

import dungnt.enums.Role;

import java.time.LocalDateTime;

public class User {
    private int id;
    private String username;
    private String passwordHash;
    private String fullName;
    private Role role = Role.STAFF;
    private boolean active;
    private LocalDateTime createAt = LocalDateTime.now();

    public User(int id, String username, String passwordHash, String fullName, Role role, boolean active, LocalDateTime createAt) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.role = role;
        this.active = active;
        this.createAt = createAt;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", username='" + username + '\'' + ", passwordHash='" + passwordHash + '\'' + ", fullName='" + fullName + '\'' + ", role=" + role + ", active=" + active + ", createAt=" + createAt + '}';
    }

    //    check admin
    public boolean isAdmin() {
        return role == Role.ADMIN;
    }

}
