package assessment;

import java.time.LocalDateTime;

class LogEntry {
    private static int counter = 1;

    private int logId;
    private String accountNumber;
    private String actionType;
    private double amount;
    private LocalDateTime timestamp;
    private String status;

    public LogEntry(String accountNumber, String actionType, double amount, String status) {
        this.logId = counter++;
        this.accountNumber = accountNumber;
        this.actionType = actionType;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.status = status;
    }

    public int getLogId() { return logId; }
    public String getAccountNumber() { return accountNumber; }
    public String getActionType() { return actionType; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return logId + " | " + accountNumber + " | " + actionType +
                " | " + amount + " | " + status + " | " + timestamp;
    }
}

