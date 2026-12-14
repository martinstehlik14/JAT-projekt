package cz.vsb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 * Uživatel, který se může přihlásit do neveřejné části.
 * Heslo se neukládá, jen jeho hash + sůl (viz PasswordHasher).
 */
@Entity
@Table(name = "uzivatel")
@NamedQuery(name = Uzivatel.FIND_BY_USERNAME,
        query = "SELECT u FROM Uzivatel u WHERE u.username = :username")
public class Uzivatel extends MyEntity {

    public static final String FIND_BY_USERNAME = "Uzivatel.findByUsername";

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String salt;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    @Override
    public String toString() {
        return username;
    }
}
