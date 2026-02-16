package assessment;

import java.util.*;

class SimpleSuspiciousDetector implements SuspiciousDetector {

    @Override
    public List<LogEntry> detect(List<LogEntry> allLogs) {

        List<LogEntry> suspicious = new ArrayList<>();
        Map<String, Deque<LogEntry>> recentMap = new HashMap<>();

        for (LogEntry log : allLogs) {

            // Rule 2: withdrawal > 50000
            if (log.getActionType().equals(Constants.WITHDRAW)
                    && log.getAmount() > 50000) {
                suspicious.add(log);
            }

            recentMap.putIfAbsent(log.getAccountNumber(), new ArrayDeque<>());
            Deque<LogEntry> dq = recentMap.get(log.getAccountNumber());

            dq.addLast(log);
            if (dq.size() > 5) dq.removeFirst();

            int failedCount = 0;
            for (LogEntry l : dq) {
                if (l.getActionType().equals(Constants.FAILED_LOGIN)) {
                    failedCount++;
                }
            }

            if (failedCount > 3) {
                suspicious.add(log);
            }
        }

        return suspicious;
    }
}
