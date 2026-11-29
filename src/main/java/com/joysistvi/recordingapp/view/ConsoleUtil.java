package com.joysistvi.recordingapp.view;

import java.util.NoSuchElementException;
import java.util.Scanner;

public final class ConsoleUtil {

    private ConsoleUtil() {
    }

    public static void clearScreen(Scanner scanner) {
        System.out.print("\nPress Enter to continue...");

        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException("Input ended");
        }

        scanner.nextLine();

        if (System.console() == null) {
            System.out.print("\n".repeat(60));
        } else {
            System.out.print("\033[H\033[2J");
        }

        System.out.flush();
    }
}
