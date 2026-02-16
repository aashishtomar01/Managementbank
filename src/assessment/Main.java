package assessment;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LogManager manager = new LogManager();

        while (true) {
            System.out.println("\n1.Add Log\n2.Get Logs by Account\n3.Recent Logs\n4.Suspicious Logs\n5.Search by Action\n6.Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Account: ");
                    String acc = sc.next();

                    System.out.print("Action: ");
                    String action = sc.next();

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    System.out.print("Status: ");
                    String status = sc.next();

                    manager.addLog(new LogEntry(acc, action, amt, status));
                    break;

                case 2:
                    System.out.print("Account: ");
                    manager.getLogsByAccount(sc.next()).forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("N: ");
                    manager.getRecentLogs(sc.nextInt()).forEach(System.out::println);
                    break;

                case 4:
                    manager.detectSuspicious().forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Action: ");
                    manager.searchByAction(sc.next()).forEach(System.out::println);
                    break;

                case 6:
                    return;
            }
        }
    }
}
