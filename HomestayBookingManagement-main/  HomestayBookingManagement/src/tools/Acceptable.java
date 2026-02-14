package tools;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Acceptable {

    private static final Scanner sc = new Scanner(System.in);
    private static final String DATE_FORMAT = "dd/MM/yyyy";

    public static String checkString(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("Error: Input cannot be empty!");
            } else {
                return input;
            }
        }
    }

    public static int checkInt(String msg, int min, int max) {
        while (true) {
            try {
                System.out.print(msg);
                String input = sc.nextLine().trim();
                int number = Integer.parseInt(input);
                if (number < min || number > max) {
                    System.err.println("Error: Number must be between " + min + " and " + max);
                } else {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.err.println("Error: Invalid integer!");
            }
        }
    }

    public static String checkRegex(String msg, String pattern, String err) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            if (input.matches(pattern)) {
                return input;
            } else {
                System.err.println(err);
            }
        }
    }

    public static String checkDate(String msg) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);
        sdf.setLenient(false);
        while (true) {
            try {
                System.out.print(msg + " (dd/MM/yyyy): ");
                String input = sc.nextLine().trim();
                sdf.parse(input);
                return input;
            } catch (ParseException e) {
                System.err.println("Error: Invalid date format or date does not exist!");
            }
        }
    }

    public static Date parseDate(String dateStr) {
        try {
            return new SimpleDateFormat(DATE_FORMAT).parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
    }

    public static boolean checkBoolean(String msg) {
        while (true) {
            System.out.print(msg + " (Y/N): ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("Yes")) {
                return true;
            } else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("No")) {
                return false;
            }
            System.err.println("Error: Please enter Y or N");
        }
    }

    public static String getStringLimit(String msg, String regex, int limit) {
        int count = 0;
        while (count < limit) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            if (input.isEmpty() || (regex != null && !input.matches(regex))) {
                count++;
                System.out.println("Invalid format! Re-enter (" + count + "/" + limit + ")");
                continue;
            }
            return input;
        }
        return null;
    }

}
