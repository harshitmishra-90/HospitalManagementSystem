package hospital.util;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleUtils {
    private static final Scanner scanner = new Scanner(System.in);

    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String CYAN   = "\u001B[36m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED    = "\u001B[31m";
    public static final String BLUE   = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";

    public static void printHeader(String title) {
        int width = 50;
        String line = "═".repeat(width);
        System.out.println(CYAN + BOLD);
        System.out.println("╔" + line + "╗");
        int padding = (width - title.length()) / 2;
        String padded = " ".repeat(Math.max(0, padding)) + title;
        System.out.printf("║%-" + width + "s║%n", padded);
        System.out.println("╚" + line + "╝");
        System.out.print(RESET);
    }

    public static void printSuccess(String msg) {
        System.out.println(GREEN + "✔  " + msg + RESET);
    }

    public static void printError(String msg) {
        System.out.println(RED + "✘  Error: " + msg + RESET);
    }

    public static void printInfo(String msg) {
        System.out.println(YELLOW + "ℹ  " + msg + RESET);
    }

    public static void printSeparator() {
        System.out.println(BLUE + "─".repeat(52) + RESET);
    }

    public static String prompt(String label) {
        System.out.print(BOLD + label + ": " + RESET);
        return scanner.nextLine().trim();
    }

    public static int promptInt(String label, int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(prompt(label));
                if (val >= min && val <= max) return val;
                printError("Please enter a number between " + min + " and " + max);
            } catch (NumberFormatException e) {
                printError("Invalid number. Try again.");
            }
        }
    }

    public static LocalDate promptDate(String label) {
        while (true) {
            try {
                String raw = prompt(label + " (YYYY-MM-DD)");
                return LocalDate.parse(raw, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                printError("Invalid date format. Use YYYY-MM-DD.");
            }
        }
    }

    public static LocalTime promptTime(String label) {
        while (true) {
            try {
                String raw = prompt(label + " (HH:MM, 24h)");
                return LocalTime.parse(raw, DateTimeFormatter.ofPattern("HH:mm"));
            } catch (DateTimeParseException e) {
                printError("Invalid time format. Use HH:MM (e.g. 14:30).");
            }
        }
    }

    public static void pauseAndContinue() {
        System.out.print(YELLOW + "\n  Press ENTER to continue..." + RESET);
        scanner.nextLine();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static Scanner getScanner() {
        return scanner;
    }
}
