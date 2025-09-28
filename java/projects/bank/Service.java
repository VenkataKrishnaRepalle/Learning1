package projects.bank;

import java.util.ArrayList;
import java.util.List;

public class Service {

    List<User> users = new ArrayList<>();
    List<Account> accounts = new ArrayList<>();
    List<Transaction> transactions = new ArrayList<>();

    public void addUser(User user) {
        System.out.println("Adding user: " + user.getFirstName() + " " + user.getLastName());
        var userCount = users.size();
        userCount++;
        user.setId(userCount);
        users.add(user);
        System.out.println("User registered successfully with ID: " + user.getId());
    }

    public User getUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    public void addAccount(Account account) {
        System.out.println("Adding account for user ID: " + account.getUserId());
        var accountCount = accounts.size();
        accountCount++;
        account.setAccountNumber(String.valueOf(accountCount));
        accounts.add(account);
        System.out.println("Account created successfully with Account Number: " + account.getAccountNumber());
    }

    public List<Account> getAccounts(String userId) {
        List<Account> userAccounts = new ArrayList<>();
        for (Account account : accounts) {
            if (String.valueOf(account.getUserId()).equals(userId)) {
                userAccounts.add(account);
            }
        }
        return userAccounts;

    }
}
