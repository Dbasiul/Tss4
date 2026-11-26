package lt.vcd;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        File file = new File("duomenys.txt");
        int count = 0;

        try {
            Scanner scanner = new Scanner(file);
            if (scanner.hasNextInt()) {
                int n = scanner.nextInt();

                if (n > 0 && scanner.hasNextInt()) {
                    int prev = scanner.nextInt();

                    for (int i = 1; i < n && scanner.hasNextInt(); i++) {
                        int current = scanner.nextInt();
                        if (current < prev) {
                            count++;
                        }
                        prev = current;
                    }
                }
            }
            scanner.close();

            System.out.println(count);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}
