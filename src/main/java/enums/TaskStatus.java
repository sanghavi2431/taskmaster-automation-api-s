package enums;

public enum TaskStatus {
	PENDING("Pending"), ACCEPTED("Accepted"), ONGOING("Ongoing"), REQUEST_FOR_CLOSURE("Request for closure"),
	REJECTED("Rejected"), COMPLETED("Completed");

	private final String status;

	TaskStatus(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}
}
