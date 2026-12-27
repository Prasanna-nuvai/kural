package io.github.prasannanuvai.kural.config;

/** What the page templates need to know about the person looking at the page. */
public class Viewer {

    private final boolean signedIn;
    private final boolean staff;

    public Viewer(boolean signedIn, boolean staff) {
        this.signedIn = signedIn;
        this.staff = staff;
    }

    public boolean isSignedIn() {
        return signedIn;
    }

    public boolean isStaff() {
        return staff;
    }
}
