/* ===================== AUDIT LOG ===================== */
class AuditLog {
    public static void log(String activity) {
        System.out.println(
                "📄 LOG: " + activity +
                        " | Time: " + LocalDateTime.now() +
                        " | IP: " + getIP()
        );
    }

    private static String getIP() {
        return "192.168.1.10"; // simulated
    }
}