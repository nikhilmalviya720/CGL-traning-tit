// Question 7: Hotel Room Tariff

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        }
        else if (room == 'D') {
            rate = 4000;
        }
        else if (room == 'U') {
            rate = 7000;
        }
        else {
            System.out.println("Invalid Room Type");
            sc.close();
            return;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + rate * 0.25;
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            rate = rate + 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f", nights, total);

        sc.close();
    }
}