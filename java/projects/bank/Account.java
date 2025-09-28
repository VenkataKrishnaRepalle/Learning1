package projects.bank;

public class Account {
    private int id;
    private int userId;
    private String accountNumber;
    private double balance;
    private AccountType accountType;
    private Status accountStatus;

    public Account(int userId,double balance, AccountType accountType) {
        this.userId = userId;
        this.balance = balance;
        this.accountType = accountType;
        this.accountStatus = Status.ACTIVE;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }
}
