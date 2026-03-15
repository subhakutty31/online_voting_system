import java.util.*;
import java.time.LocalDateTime;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Base64;
import javax.swing.JOptionPane;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final Map<String, Vote> voteDB = Collections.synchronizedMap(new HashMap<>());

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== ELECTRONIC VOTING MACHINE ===");
            System.out.println("1. Voter");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Select Role: ");

            int role;
            try {
                role = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Invalid input");
                continue;
            }

            switch (role) {
                case 1 -> voterFlow();
                case 2 -> adminFlow();
                case 3 -> {
                    System.out.println("🛑 System shutting down...");
                    sc.close();
                    return;
                }
                default -> System.out.println("❌ Invalid option");
            }
        }
    }

    