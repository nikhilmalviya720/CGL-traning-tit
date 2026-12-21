// 2. Freight Cargo Tariff Calculator

class FreightCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazard = sc.next();
        String priority = sc.next();

        double rate;

        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        } else {
            System.out.println("Invalid zone");
            return;
        }

        double base = weight * rate;
        double heavy = 0;
        double fee = 0;

        if (weight > 50) {
            heavy = base * 0.10;
        }

        if (hazard.equalsIgnoreCase("Yes")) {
            fee = 500;
        }

        double total = base + heavy + fee;

        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge : Rs %.2f\n", base);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f\n", heavy);
        System.out.printf("Hazard Escort Fee : Rs %.2f\n", fee);
        System.out.printf("Priority Total : Rs %.2f\n", total);
    }
}
