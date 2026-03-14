import java.util.Scanner;

public class GuardianAI {

    // list of suspicious phishing keywords
    static String[] phishingKeywords = {
        "click here",
        "verify account",
        "update password",
        "bank account",
        "urgent",
        "login now",
        "free gift",
        "winner",
        "claim prize",
        "limited offer"
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== GuardianAI Phishing Detector =====");
        System.out.print("Enter message or link to check: ");

        String message = sc.nextLine().toLowerCase();

        boolean isPhishing = false;

        // check if message contains suspicious keywords
        for (String keyword : phishingKeywords) {
            if (message.contains(keyword)) {
                isPhishing = true;
                break;
            }
        }

        if (isPhishing) {
            System.out.println("Result: WARNING ⚠");
            System.out.println("This message may be a phishing attempt.");
        } else {
            System.out.println("Result: SAFE ✔");
            System.out.println("This message looks safe.");
        }

        sc.close();
    }
}