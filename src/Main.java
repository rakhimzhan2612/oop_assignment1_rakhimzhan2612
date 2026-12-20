import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Task 1: 6 шкафчиков (10, 20, 20, 30, 50, 80)
        LockerRoom room = new LockerRoom(6);
        int[] initialSizes = {10, 20, 20, 30, 50, 80};
        for (int s : initialSizes) {
            room.addLocker(s);
        }
        room.printStatus();
        System.out.println("--- Enter commands (put Name Size, take Name, where Name, status, report, exit) ---");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String cmd = parts[0].toLowerCase();

            switch (cmd) {
                case "put":
                    if (parts.length != 3) {
                        System.out.println("Error: usage is 'put <name> <size>'");
                        break;
                    }
                    String name = parts[1];
                    int size;
                    try {
                        size = Integer.parseInt(parts[2]);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: bag size must be a number");
                        break;
                    }
                    try {
                        Student student = new Student(name, size);
                        room.put(student);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "take":
                    if (parts.length != 2) {
                        System.out.println("Error: usage is 'take <name>'");
                        break;
                    }
                    room.take(parts[1]);
                    break;

                case "where":
                    if (parts.length != 2) {
                        System.out.println("Error: usage is 'where <name>'");
                        break;
                    }
                    room.where(parts[1]);
                    break;

                case "status":
                    room.printStatus();
                    break;

                case "report":
                    room.printReport();
                    break;

                case "exit":
                    scanner.close();
                    return;

                default:
                    System.out.println("Error: unknown command");
            }
        }
    }
}