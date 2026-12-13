package com.trainreservation.model;

/**
 * User.java
 * Represents a registered user of the system.
 * Maps to the `users` table in the database.
 */
public class User {

    private int    userId;
    private String username;
    private String password;   // stored as a hash — never plain text
    private String fullName;
    private String email;
    private String phone;
    private String role;       // "ADMIN" or "CUSTOMER"

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    public User() {}

    public User(String username, String password, String fullName,
                String email, String phone, String role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email    = email;
        this.phone    = phone;
        this.role     = role;
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public int    getUserId()   { return userId;   }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getEmail()    { return email;    }
    public String getPhone()    { return phone;    }
    public String getRole()     { return role;     }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    public void setUserId(int userId)        { this.userId   = userId;   }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email)       { this.email    = email;    }
    public void setPhone(String phone)       { this.phone    = phone;    }
    public void setRole(String role)         { this.role     = role;     }

    // -------------------------------------------------------------------------
    // Helper
    // -------------------------------------------------------------------------

    /** Returns true if this user has the Admin role. */
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }

    @Override
    public String toString() {
        return "User{userId=" + userId + ", username='" + username + "', role='" + role + "'}";
    }
}