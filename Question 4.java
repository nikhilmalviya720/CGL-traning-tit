// 4. Clock Angle Between Hour and Minute Hands

class ClockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int h = sc.nextInt();
        int m = sc.nextInt();

        double hour = (h % 12) * 30 + m * 0.5;
        double minute = m * 6;

        double angle = Math.abs(hour - minute);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees",
                          h, m, angle);
    }
}