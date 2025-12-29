import java.util.Random;
import java.util.Scanner;

class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }
}

class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }
}

class BlinkingMessage implements Runnable {
    private String message;
    private boolean keepBlinking;

    public BlinkingMessage(String message) {
        this.message = message;
        this.keepBlinking = true;
    }

    public void stopBlinking() {
        this.keepBlinking = false;
    }

    @Override
    public void run() {
        while (keepBlinking) {
            System.out.print("\r" + message);
            try {
                Thread.sleep(500);
                System.out.print("\r" + createSpaces(message.length()));
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Blinking interrupted");
            }
        }
        System.out.println("\r" + message);
    }

    private String createSpaces(int length) {
        StringBuilder spaces = new StringBuilder();
        for (int i = 0; i < length; i++) {
            spaces.append(' ');
        }
        return spaces.toString();
    }
}

public class HotelReservationSystem {
    private Admin admin;
    private int attempts;
    private final int maxAttempts = 3;

    public HotelReservationSystem() {
        this.admin = new Admin("admin", "admin123");
        this.attempts = 0;
        displayWelcomeMessage();
    }

    private void displayWelcomeMessage() {
        BlinkingMessage welcomeMessage = new BlinkingMessage("Welcome to the Hotel Reservation System!");
        Thread thread = new Thread(welcomeMessage);
        thread.start();
        try {
            Thread.sleep(5000); // Let it blink for 5 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        welcomeMessage.stopBlinking();
    }

    public void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();

        if (!username.equals(admin.getUsername())) {
            System.out.println("Invalid username! Exiting the program.");
            System.exit(0);
        }

        while (attempts < maxAttempts) {
            System.out.print("Enter admin password: ");
            String password = scanner.nextLine();
            if (admin.checkPassword(password)) {
                System.out.println("Login successful!");
                return;
            } else {
                attempts++;
                System.out.println("Wrong password! Attempts left: " + (maxAttempts - attempts));
            }
        }
        System.out.println("Maximum attempts reached.");
        forgotPassword(scanner);
    }

    private void forgotPassword(Scanner scanner) {
        System.out.print("Do you want to reset your password? (yes/no): ");
        String choice = scanner.nextLine().trim().toLowerCase();
        if (choice.equals("yes")) {
            System.out.print("Enter your registered mobile number: ");
            String mobileNumber = scanner.nextLine();
            sendOtp(mobileNumber, scanner);
        } else {
            System.out.println("Exiting the program.");
            System.exit(0);
        }
    }

    private void sendOtp(String mobileNumber, Scanner scanner) {
        Random random = new Random();
        int otp = random.nextInt(9000) + 1000;
        System.out.println("OTP sent to " + mobileNumber + ": " + otp);
        verifyOtp(otp, scanner);
    }

    private void verifyOtp(int otp, Scanner scanner) {
        for (int attempt = 0; attempt < 3; attempt++) {
            System.out.print("Enter the OTP: ");
            int enteredOtp = scanner.nextInt();
            if (enteredOtp == otp) {
                System.out.print("Enter your new password: ");
                scanner.nextLine(); // Consume the newline
                String newPassword = scanner.nextLine();
                admin.setPassword(newPassword);
                System.out.println("Password reset successful!");
                return;
            } else {
                System.out.println("Wrong OTP! Attempts left: " + (2 - attempt));
            }
        }
        System.out.println("Maximum OTP attempts reached. Exiting the program.");
        System.exit(0);
    }

    public static void main(String[] args) {
        HotelReservationSystem system = new HotelReservationSystem();
        system.login();
    }
}