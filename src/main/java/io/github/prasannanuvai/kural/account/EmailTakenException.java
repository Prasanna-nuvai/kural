package io.github.prasannanuvai.kural.account;

public class EmailTakenException extends RuntimeException {

    public EmailTakenException() {
        super("This email already has an account");
    }
}
