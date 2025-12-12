package authentification.model;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Classe User - Représente un utilisateur du système
 * Classe mère pour tous les types d'utilisateurs
 */
public class User {
    private final String username;
    private final String passwordHash;
    private final String salt;
    private final String role; // "ADMIN_UNI" ou "CLUB"
    private final String clubName; // Nom du club (null pour admin université)

    public User(String username, String password, String role, String clubName) throws NoSuchAlgorithmException {
        this.username = username;
        this.salt = generateSalt();
        this.passwordHash = hashPassword(password, this.salt);
        this.role = role;
        this.clubName = clubName;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String getClubName() {
        return clubName;
    }

    public boolean verifyPassword(String password) {
        try {
            String hashedInput = hashPassword(password, this.salt);
            return this.passwordHash.equals(hashedInput);
        } catch (NoSuchAlgorithmException e) {
            return false;
        }
    }

    private static String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    private static String hashPassword(String password, String salt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(Base64.getDecoder().decode(salt));
        byte[] hashedPassword = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hashedPassword);
    }
}
