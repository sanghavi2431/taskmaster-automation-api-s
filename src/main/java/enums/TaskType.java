package enums;

public enum TaskType {

    COMPLETED("Completed",4),
    ACCEPTED("Accepted",2),
    ONGOING("Ongoing",3),
    REQUEST_FOR_CLOSURE("Request for closure",6),
    PENDING("Pending",0),
    REJECTED("Rejected",7);

    private final String label;
    private final int index;

    TaskType(String label, int index) {
        this.label = label;
        this.index = index;
    }

    public String getLabel() {
        return label;
    }

    public int getIndex() {
        return index;
    }
}