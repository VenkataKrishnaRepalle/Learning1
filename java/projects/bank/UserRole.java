package projects.bank;

public enum UserRole {
    CUSTOMER,
    ADMIN;

    public static UserRole fromString(String role) {
        for (UserRole userRole : UserRole.values()) {
            if (userRole.name().equalsIgnoreCase(role)) {
                return userRole;
            }
        }
        return null;
    }
}
