
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TaskService service = new TaskService();
        boolean running = true;
        Scanner scanner = new Scanner(System.in);

        final String RED = "\u001B[31m";
        final String GREEN = "\u001B[32m";
        final String RESET = "\u001B[0m";
        final String YELLOW = "\u001B[33m";
        final String BLUE = "\u001B[34m";
        final String CYAN = "\u001B[96m";
        final String WHITE = "\u001B[97m";

        while (running) {

            System.out.printf(
                    "%s _____  _    ____  _  __   _____ ____      _    ____ _  ______ ____  \n" +
                            "|_   _|/ \\  / ___|| |/ /  |_   _|  _ \\    / \\  / ___| |/ / ___|  _ \\ \n" +
                            "  | | / _ \\ \\___ \\| ' /     | | | |_) |  / _ \\| |   | ' / |  _| |_) |\n" +
                            "  | |/ ___ \\ ___) | . \\     | | |  _ <  / ___ \\ |___| . \\ |_| |  _ <\n" +
                            "  |_/_/   \\_\\____/|_|\\_\\    |_| |_| \\_\\/_/   \\_\\____|_|\\_\\____|_| \\_\\\n" +
                            "%s\n" +
                            "%s                    [ TASK TRACKER v1.0 ]\n" +
                            "%s                             Organize%n",
                    YELLOW, RESET, CYAN, WHITE, RESET
            );

            System.out.println(
                    "\n1\tAdd task\n" +
                            "2\tList tasks\n" +
                            "3\tUpdate status\n" +
                            "4\tRemove task\n" +
                            "5\tExit"
            );

            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println(RED + "\nInvalid option!\n" + RESET);
                scanner.nextLine();
                continue;
            }

            int option = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (option) {

                    case 1:
                        System.out.println(YELLOW + "\n=== ADD TASK ===" + RESET);

                        System.out.print("Enter task description: ");
                        String description = scanner.nextLine();

                        if (description.equalsIgnoreCase("exit")) {
                            break;
                        }

                        service.addTask(description);

                        System.out.println(YELLOW + "\n======================\n" + RESET);
                        break;

                    case 2:
                        System.out.println(GREEN + "\n=== TASK LIST ===\n" + RESET);

                        service.listTasks();

                        System.out.println(GREEN + "\n======================\n" + RESET);
                        break;

                    case 3:
                        System.out.println(BLUE + "\n=== UPDATE TASK STATUS ===" + RESET);

                        System.out.print("Task ID (or 0 to go back): ");

                        if (!scanner.hasNextInt()) {
                            System.out.println(RED + "Invalid ID!" + RESET);
                            scanner.nextLine();
                            break;
                        }

                        int id = scanner.nextInt();
                        scanner.nextLine();

                        if (id <= 0) {
                            break;
                        }

                        boolean validStatus = false;

                        while (!validStatus) {
                            System.out.print(
                                    "New status (PENDING, IN_PROGRESS, COMPLETED): "
                            );

                            String status = scanner.nextLine().strip();

                            if (status.equalsIgnoreCase("exit")) {
                                break;
                            }

                            switch (status.toUpperCase()) {

                                case "PENDING":
                                    service.updateStatus(id, TaskStatus.PENDING);
                                    validStatus = true;
                                    break;

                                case "IN_PROGRESS":
                                    service.updateStatus(id, TaskStatus.IN_PROGRESS);
                                    validStatus = true;
                                    break;

                                case "COMPLETED":
                                    service.updateStatus(id, TaskStatus.COMPLETED);
                                    validStatus = true;
                                    break;

                                default:
                                    System.out.println("Invalid status! Try again.");
                            }
                        }

                        System.out.println(BLUE + "\n======================\n" + RESET);
                        break;

                    case 4:
                        System.out.println(RED + "\n=== REMOVE TASK ===\n" + RESET);

                        System.out.print("Task ID (or 0 to go back): ");

                        if (!scanner.hasNextInt()) {
                            System.out.println(RED + "Invalid ID!" + RESET);
                            scanner.nextLine();
                            break;
                        }

                        int removeId = scanner.nextInt();
                        scanner.nextLine();

                        if (removeId <= 0) {
                            break;
                        }

                        service.removeTask(removeId);

                        System.out.println(RED + "\n======================\n" + RESET);
                        break;

                    case 5:
                        running = false;
                        System.out.println(WHITE + "\nClosing Task Tracker..." + RESET);
                        break;

                    default:
                        System.out.println(RED + "Invalid option!" + RESET);
                        break;
                }

            } catch (IOException e) {
                System.out.println(RED + "Error saving or accessing tasks: " + e.getMessage() + RESET);
            }
        }

        scanner.close();
    }
}
