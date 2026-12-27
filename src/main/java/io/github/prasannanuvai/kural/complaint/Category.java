package io.github.prasannanuvai.kural.complaint;

public enum Category {

    HOSTEL("Hostel"),
    CLASSROOM("Classroom"),
    LAB("Lab"),
    LIBRARY("Library"),
    TRANSPORT("Transport"),
    CANTEEN("Canteen"),
    OTHER("Other");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
