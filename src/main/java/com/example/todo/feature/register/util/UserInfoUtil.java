package com.example.todo.feature.register.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

public class UserInfoUtil {
    // ====================== VERIFY PASSWORD (FIXED) ======================
    public static boolean verifyPassword(String rawPassword, String storedEncodedPassword) {
        try {
            // Decode the stored password
            byte[] decoded = Base64.getDecoder().decode(storedEncodedPassword);

            // Extract salt (first 16 bytes)
            byte[] salt = new byte[16];
            System.arraycopy(decoded, 0, salt, 0, 16);

            // Extract hash (remaining bytes)
            byte[] storedHash = new byte[decoded.length - 16];
            System.arraycopy(decoded, 16, storedHash, 0, storedHash.length);

            // Re-encode input password with the same salt
            byte[] inputHash = hashWithSalt(rawPassword, salt);

            // Compare hashes
            return java.util.Arrays.equals(inputHash, storedHash);

        } catch (Exception e) {
            return false;
        }
    }

    // ====================== ENCODE PASSWORD (for registration) ======================
    public static String encodePassword(String rawPassword) {
        try {
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[16];
            random.nextBytes(salt);

            byte[] hash = hashWithSalt(rawPassword, salt);

            // Combine salt + hash
            byte[] combined = new byte[salt.length + hash.length];
            System.arraycopy(salt, 0, combined, 0, salt.length);
            System.arraycopy(hash, 0, combined, salt.length, hash.length);

            return Base64.getEncoder().encodeToString(combined);

        } catch (Exception e) {
            throw new RuntimeException("Password encoding failed", e);
        }
    }

    // ====================== HELPER METHOD ======================
    public static byte[] hashWithSalt(String rawPassword, byte[] salt)
            throws NoSuchAlgorithmException, InvalidKeySpecException {

        int iterations = 60000;
        int keyLength = 256;

        PBEKeySpec spec = new PBEKeySpec(rawPassword.toCharArray(), salt, iterations, keyLength);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        return factory.generateSecret(spec).getEncoded();
    }

}
