package cz.vsb.security;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/** Hashování hesel pomocí PBKDF2 (součást JDK, žádná knihovna navíc). */
public final class PasswordHasher {

    private static final int ITERACE = 65_536;
    private static final int DELKA_BITU = 256;
    private static final SecureRandom RANDOM = new SecureRandom();

    private PasswordHasher() {
    }

    public static String novaSul() {
        byte[] sul = new byte[16];
        RANDOM.nextBytes(sul);
        return Base64.getEncoder().encodeToString(sul);
    }

    public static String hash(String heslo, String sul) {
        try {
            PBEKeySpec spec = new PBEKeySpec(heslo.toCharArray(),
                    Base64.getDecoder().decode(sul), ITERACE, DELKA_BITU);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Nelze spočítat hash hesla", e);
        }
    }

    /** Porovnání v konstantním čase – nevyzradí přes časování, kolik znaků sedí. */
    public static boolean overit(String heslo, String sul, String ocekavanyHash) {
        byte[] spocitany = hash(heslo, sul).getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(spocitany, ocekavanyHash.getBytes(StandardCharsets.UTF_8));
    }
}
