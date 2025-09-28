package projects.bank;

public enum AccountType {
    SAVINGS,
    CHECKING,
    BUSINESS;

    public static AccountType fromString(String type) {
        for (AccountType accountType : AccountType.values()) {
            if (accountType.name().equalsIgnoreCase(type)) {
                return accountType;
            }
        }
        return null;
    }
}