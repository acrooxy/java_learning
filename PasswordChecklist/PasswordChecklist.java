import java.util.Scanner;

public class PasswordChecklist {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Password Checklist");
        System.out.println("Use a sample password, not a real password.");
        System.out.print("Enter a password to check: ");
        String password = scanner.nextLine();

        boolean longEnough = password.length() >= 8;
        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasNumber = false;
        boolean hasSymbol = false;

        for (int i = 0; i < password.length(); i++) {
            char character = password.charAt(i);

            if (Character.isUpperCase(character)) {
                hasUppercase = true;
            }

            if (Character.isLowerCase(character)) {
                hasLowercase = true;
            }

            if (Character.isDigit(character)) {
                hasNumber = true;
            }

            if (!Character.isLetterOrDigit(character) && !Character.isWhitespace(character)) {
                hasSymbol = true;
            }
        }

        showCheck("At least 8 characters", longEnough);
        showCheck("Has an uppercase letter", hasUppercase);
        showCheck("Has a lowercase letter", hasLowercase);
        showCheck("Has a number", hasNumber);
        showCheck("Has a symbol", hasSymbol);

        int checksPassed = 0;

        if (longEnough) {
            checksPassed++;
        }
        if (hasUppercase) {
            checksPassed++;
        }
        if (hasLowercase) {
            checksPassed++;
        }
        if (hasNumber) {
            checksPassed++;
        }
        if (hasSymbol) {
            checksPassed++;
        }

        System.out.println("Checks passed: " + checksPassed + " out of 5");
        System.out.println("This is a basic practice checklist, not a full security check.");

        scanner.close();
    }

    public static void showCheck(String checkName, boolean passed) {
        if (passed) {
            System.out.println(checkName + ": yes");
        } else {
            System.out.println(checkName + ": no");
        }
    }
}
