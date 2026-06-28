package com.example.mybookcatalog;

public class AuthManager {
    private static AuthManager instance;
    private User currentUser;

    private AuthManager() {
        // Default to Guest
        currentUser = new User("Guest", User.Role.GUEST);
    }

    public static AuthManager getInstance() {
        if (instance == null) {
            instance = new AuthManager();
        }
        return instance;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void login(String username, User.Role role) {
        currentUser = new User(username, role);
    }

    public void logout() {
        currentUser = new User("Guest", User.Role.GUEST);
    }

    public boolean isGuest() {
        return currentUser.getRole() == User.Role.GUEST;
    }

    public boolean isLoggedIn() {
        return currentUser.getRole() == User.Role.USER;
    }
}