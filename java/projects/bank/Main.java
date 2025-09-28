package projects.bank;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;


public class Main {
    static Service service = new Service();
    static Scanner input = new Scanner(System.in);
    private static final Logger LOG = Logger.getAnonymousLogger();
    
    private static final String EMAIL_INPUT_REQUEST = "Enter Email:";

    int userId = 0;

    public void userRegistration() throws InterruptedException {
        LOG.info("User Registration selected");

        LOG.info("Enter First Name:");
        String firstName = input.nextLine();

        LOG.info("Enter Last Name:");
        String lastName = input.nextLine();

        boolean isEmailValid = false;
        String email = null;
        while (!isEmailValid) {
            LOG.info(EMAIL_INPUT_REQUEST);
            email = input.next();
            if (service.getUserByEmail(email) != null) {
                LOG.info("Email already exists. Please try a different email.");
            } else {
                isEmailValid = true;
            }
        }

        boolean passwordInputValid = false;
        String password = null;
        while (!passwordInputValid) {
            LOG.info("Enter Password:");
            password = input.next();
            LOG.info("Re-enter Password:");
            String reEnteredPassword = input.next();
            if (!password.equals(reEnteredPassword)) {
                LOG.info("Passwords do not match. Please try again.");
            } else {
                passwordInputValid = true;
            }
        }

        LOG.info("Enter Phone Number:");
        String phoneNumber = input.next();

        LOG.info("Registration Started:");

        User user = new User(firstName, lastName, email, password, phoneNumber);
        service.addUser(user);
        LOG.info("Login with your new credentials, System redirecting to login page...");
        Thread.sleep(3000);
        userLogin(true);
    }

    public void userLogin(boolean showDashboard) {
        boolean loginSuccess = false;
        int tries = 0;
        while (!loginSuccess) {
            if (tries == 0) {
                LOG.info("Please login to your account");
            } else if (tries < 3) {
                LOG.info("Please try again to login to your account");
            } else {
                LOG.info("Maximum login attempts exceeded. Exiting...");
                exit();
            }
            LOG.info(EMAIL_INPUT_REQUEST);
            String loginEmail = input.next();
            LOG.info("Enter Password:");
            String loginPassword = input.next();
            User existingUser = service.getUserByEmail(loginEmail);
            if (existingUser == null || !existingUser.getPassword().equals(loginPassword)) {
                LOG.info("Invalid email or password. Login failed. Try again.");
                tries++;
            } else {
                userId = existingUser.getId();
                LOG.info("Login successful. Welcome " + existingUser.getFirstName() + "!");
                loginSuccess = true;
            }
        }
        if (showDashboard) {
            dashboard();
        }
    }

    public void forgotPassword() throws InterruptedException {
        LOG.info("Forgot Password selected");
        int tries = 0;
        boolean forgotPasswordSuccess = false;
        while (!forgotPasswordSuccess) {
            if (tries == 0) {
                LOG.info("Please enter your registered email to reset your password");
            } else if (tries < 3) {
                LOG.info("Please try again to enter your registered email to reset your password");
            } else {
                LOG.info("Maximum attempts exceeded. Exiting...");
                exit();
            }
            LOG.info(EMAIL_INPUT_REQUEST);
            String email = input.next();
            User existingUser = service.getUserByEmail(email);
            if (existingUser == null) {
                LOG.info("Email not found. Please try again.");
                tries++;
            } else {
                boolean passwordInputValid = false;
                int invalidAttempts = 0;
                String newPassword = null;
                while (!passwordInputValid) {
                    if (invalidAttempts == 0) {
                        LOG.info("Setup a new password for your account");
                    } else if (invalidAttempts < 3) {
                        LOG.info("Please try again to setup a new password for your account");
                    } else {
                        LOG.info("Maximum attempts exceeded for password change. Exiting...");
                        exit();
                    }
                    LOG.info("Enter New Password:");
                    newPassword = input.next();
                    LOG.info("Re-enter New Password:");
                    String reEnteredPassword = input.next();
                    if (!newPassword.equals(reEnteredPassword)) {
                        LOG.info("Passwords do not match. Please try again.");
                        invalidAttempts++;
                    } else {
                        passwordInputValid = true;
                    }
                }
                existingUser.setPassword(newPassword);
                LOG.info("Password reset successful. Please login with your new credentials.");
                forgotPasswordSuccess = true;
                LOG.info("System redirecting to login page...");
                Thread.sleep(3000);
                userLogin(true);
            }
        }
    }

    public void exit() {
        LOG.info("Exiting...");
        System.exit(0);
    }

    public void dashboard() {
        LOG.info("Welcome to your dashboard");
        LOG.info("1. Create Account");
        LOG.info("2. View Accounts");
        LOG.info("3. Logout");
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                createAccount();
                break;
            case 2:
                viewAccounts();
                break;
            case 3:
                exit();
                break;
            default:
                LOG.info("Invalid choice. Please try again.");
                break;
        }
    }

    private void createAccount() {
        loginValidation();
        LOG.info("Create Account selected");

        boolean accountTypeExists = false;
        while (!accountTypeExists) {
            LOG.info("Enter Account Type (SAVINGS, CHECKING, BUSINESS):");
            String accountTypeInput = input.next();
            AccountType.fromString(accountTypeInput);
            AccountType accountType = AccountType.fromString(accountTypeInput);
            if (accountType == null) {
                LOG.info("Invalid account type. Please try again.");
                LOG.info("Available account types are: SAVINGS, CHECKING, BUSINESS");
            } else {
                accountTypeExists = true;
                LOG.info("Account Type selected: " + accountType);
                LOG.info("Enter Initial Deposit Amount:");
                double initialDeposit = input.nextDouble();
                Account newAccount = new Account(userId, initialDeposit, accountType);
                service.addAccount(newAccount);
                LOG.info("Account created successfully with Account Number: " + newAccount.getAccountNumber());
            }
        }
        dashboard();
    }

    public void viewAccounts() {
        loginValidation();
        LOG.info("View Accounts selected");
        List<Account> accounts = service.getAccounts(String.valueOf(userId));
        if (accounts.isEmpty()) {
            LOG.info("No accounts found.");
        } else {
            LOG.info("Your Accounts:");
            for (Account account : accounts) {
                LOG.info("Account Number: " + account.getAccountNumber() + ", Type: " + account.getAccountType() + ", Balance: " + account.getBalance());
            }
        }

        LOG.info("Press any key to return to dashboard");
        input.next();
        dashboard();
    }

    public void loginValidation() {
        if (userId == 0) {
            boolean userIdValid = false;
            while (!userIdValid) {
                LOG.info("User Session Expired. Please login again to continue.");
                userLogin(false);
                if (userId != 0) {
                    userIdValid = true;
                    LOG.info("Login successful. Welcome back!");
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Main app = new Main();
        LOG.info("Welcome to the Banking System");
        LOG.info("Please select an option:");
        LOG.info("1. User Registration");
        LOG.info("2. User Login");
        LOG.info("3. Forgot password");
        LOG.info("4. Exit");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                app.userRegistration();
                break;
            case 2:
                app.userLogin(true);
                break;
            case 3:
                app.forgotPassword();
                break;
            case 4:
                app.exit();
                break;
            default:
                LOG.info("Invalid choice. Please try again.");
                break;
        }
    }
}
