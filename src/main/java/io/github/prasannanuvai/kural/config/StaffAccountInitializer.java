package io.github.prasannanuvai.kural.config;

import io.github.prasannanuvai.kural.account.AccountService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/** Creates the first staff account, because staff cannot register on the website. */
@Component
public class StaffAccountInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(StaffAccountInitializer.class);

    private final AccountService accountService;
    private final String email;
    private final String password;

    public StaffAccountInitializer(AccountService accountService,
            @Value("${kural.staff.email}") String email,
            @Value("${kural.staff.password}") String password) {
        this.accountService = accountService;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (password.isBlank()) {
            log.info("KURAL_STAFF_PASSWORD is not set, so no staff account was created");
            return;
        }
        accountService.createStaffIfMissing(email, password);
    }
}
