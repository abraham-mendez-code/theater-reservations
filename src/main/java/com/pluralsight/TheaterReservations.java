package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TheaterReservations {

    public static Scanner userInput = new Scanner(System.in);

    // Regex to find one or more digits or one or more horizontal whitespace
    static String nameRegex ="^[A-Za-z](?:[A-Za-z .-]*[A-Za-z])?$";

    // Compile the regular expression
    static Pattern namePattern = Pattern.compile(nameRegex);

    public static void main(String[] args) {

        // this uses getFullName function to prompt user for input and stores it in the name variable
        String fullName = getFullName();
        String reserveDate = getDate();
        String tickets = getTickets();

        System.out.printf("%s reserved for %s under %s", tickets, reserveDate, fullName);

    }

    // validate entry for name
    public static boolean validName(String input) {
        Matcher matcher = namePattern.matcher(input);

        if (matcher.find()) {
            return true;
        } else {
            return false;
        }

    }

    // prompt user for full name
    public static String getFullName() {

        boolean validated = false;
        String input = "";

        while (validated != true){

            System.out.println("Enter your full name: ");
            input = userInput.nextLine().trim();

            validated = validName(input);

            if (!validated) {
                System.out.println("Invalid entry. your name cannot contain numbers, special characters or be blank.");
            }

        }
        String[] cleanedName = cleanName(input);
        String nameFormatted = cleanedName[cleanedName.length - 1] + ", "+ cleanedName[0];

        return nameFormatted;
    }

    // prompt user for date
    public static String getDate() {

        boolean validated = false;
        String reserveDate= "";

        //while (validated != true){

            System.out.println("What date will you be coming (MM/DD/YYYY): ");
            reserveDate = userInput.nextLine().trim();

            DateTimeFormatter formatter;

            formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

            reserveDate = String.valueOf(LocalDate.parse(reserveDate, formatter));

       // }

        return reserveDate;

    }

    // prompt user for input of string count
    public static String getTickets() {

        System.out.print("How many tickets would you like? ");
        String input = userInput.nextLine();

        int ticketCount = Integer.parseInt(input);

        String tickets = "";

        if (ticketCount == 1) {
            tickets = ticketCount + " ticket";
        } else {
            tickets = ticketCount + " tickets";
        }

        return tickets;
    }

    // format the name to remove white spaces from the input
    public static String[] cleanName(String rawName) {

        String[] splitName = rawName.trim().split("\\s+");

        return splitName;
    }

}
