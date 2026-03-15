/* ===================== VOTE ===================== */
class Vote {

    private final String encryptedVote;
    private final String hash;

    public Vote(String candidate) {
        this.encryptedVote = SecurityUtil.encrypt(candidate);
        this.hash = SecurityUtil.hash(encryptedVote);
    }

    public String getEncryptedVote() {
        return encryptedVote;
    }

    public boolean verifyIntegrity() {
        return hash.equals(SecurityUtil.hash(encryptedVote));
    }
}