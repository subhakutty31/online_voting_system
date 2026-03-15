/* ===================== SECURITY ===================== */
class SecurityUtil {

    private static final String KEY = "1234567890123456"; // AES 128-bit

    public static String encrypt(String data) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    new SecretKeySpec(KEY.getBytes(), "AES")
            );
            return Base64.getEncoder()
                    .encodeToString(cipher.doFinal(data.getBytes()));
        } catch (Exception e) {
            System.out.println("Encryption error: " + e.getMessage());
            return "";
        }
    }

    public static String decrypt(String encrypted) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(
                    Cipher.DECRYPT_MODE,
                    new SecretKeySpec(KEY.getBytes(), "AES")
            );
            return new String(cipher.doFinal(
                    Base64.getDecoder().decode(encrypted)
            ));
        } catch (Exception e) {
            System.out.println("Decryption error: " + e.getMessage());
            return "";
        }
    }

    public static String hash(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(data.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes)
                sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }
}
