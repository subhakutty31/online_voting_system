/* ===================== AUTHENTICATION ===================== */
class AadhaarAuth {
    public static boolean authenticate(String aadhaar) {
        return aadhaar.matches("\\d{12}");
    }
}

class BiometricAuth {
    public static boolean verify(Scanner sc) {
        // Simulate a random 4-digit OTP
        int otp = (int)(Math.random() * 9000 + 1000);
        System.out.print("Enter Biometric OTP (" + otp + "): ");
        try {
            int input = Integer.parseInt(sc.nextLine());
            return input == otp;
        } catch (Exception e) {
            return false;
        }
    }
}