package io.github.prasannanuvai.kural.complaint;

public class InvalidStatusChangeException extends RuntimeException {

    public InvalidStatusChangeException(Status from, Status to) {
        super("A complaint cannot move from \"" + from.getLabel() + "\" to \"" + to.getLabel() + "\"");
    }
}
