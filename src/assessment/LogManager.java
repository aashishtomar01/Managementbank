package assessment;

import java.util.*;

class LogManager {

    private List<LogEntry> allLogs = new ArrayList<>();
    private Map<String, List<LogEntry>> accountMap = new HashMap<>();
    private Map<String, List<LogEntry>> actionMap = new HashMap<>();
    private Deque<LogEntry> recentDeque = new ArrayDeque<>();
    private SuspiciousDetector detector = new SimpleSuspiciousDetector();

    public void addLog(LogEntry log) {

        allLogs.add(log);

        accountMap.computeIfAbsent(log.getAccountNumber(),
                k -> new ArrayList<>()).add(log);

        actionMap.computeIfAbsent(log.getActionType(),
                k -> new ArrayList<>()).add(log);

        recentDeque.addLast(log);
        if (recentDeque.size() > 1000) {
            recentDeque.removeFirst();
        }
    }

    public List<LogEntry> getLogsByAccount(String accountNumber) {
        return accountMap.getOrDefault(accountNumber, new ArrayList<>());
    }

    public List<LogEntry> getRecentLogs(int n) {
        List<LogEntry> result = new ArrayList<>();
        Iterator<LogEntry> it = recentDeque.descendingIterator();

        while (it.hasNext() && n-- > 0) {
            result.add(it.next());
        }
        return result;
    }

    public List<LogEntry> detectSuspicious() {
        return detector.detect(allLogs);
    }

    public List<LogEntry> searchByAction(String action) {
        return actionMap.getOrDefault(action, new ArrayList<>());
    }
}
