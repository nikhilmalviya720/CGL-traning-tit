import java.util.Scanner;

class NextDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        int days;

        if (m < 1 || m > 12 || y < 1) {
            System.out.println("Invalid Date");
            return;
        }

        if (m == 2) {
            if (y % 400 == 0 || (y % 4 == 0 && y % 100 != 0)) {
                days = 29;
            } else {
                days = 28;
            }
        } else if (m == 4 || m == 6 || m == 9 || m == 11) {
            days = 30;
        } else {
            days = 31;
        }

        if (d < 1 || d > days) {
            System.out.println("Invalid Date");
            return;
        }

        d++;

        if (d > days) {
            d = 1;
            m++;
        }

        if (m > 12) {
            m = 1;
            y++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d", d, m, y);

        sc.close();
    }
}