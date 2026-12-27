package io.github.prasannanuvai.kural.account;

import java.util.Locale;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository accounts;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accounts, PasswordEncoder passwordEncoder) {
        this.accounts = accounts;
        this.passwordEncoder = passwordEncoder;
    }

    public Account registerStudent(String fullName, String email, String password) {
        return create(fullName, email, password, Role.STUDENT);
    }

    public void createStaffIfMissing(String email, String password) {
        if (!accounts.existsByEmail(normalize(email))) {
            try {
                create("College Staff", email, password, Role.STAFF);
            } catch (EmailTakenException e) {
                // Another copy of the app started at the same time and created it first.
            }
        }
    }

    private Account create(String fullName, String email, String password, Role role) {
        String cleanEmail = normalize(email);
        if (accounts.existsByEmail(cleanEmail)) {
            throw new EmailTakenException();
        }
        Account account = new Account(fullName.trim(), cleanEmail, passwordEncoder.encode(password), role);
        try {
            return accounts.saveAndFlush(account);
        } catch (DataIntegrityViolationException e) {
            // Two people registered the same email at the same moment.
            throw new EmailTakenException();
        }
    }

    static String normalize(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
