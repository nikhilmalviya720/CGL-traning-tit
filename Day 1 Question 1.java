// 1. Annual Income Tax Calculator

import java.util.Scanner;

class TaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double income = sc.nextDouble();
        double tax;

        if (income <= 300000) {
            tax = 0;
        } else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        } else if (income <= 1200000) {
            tax = 20000 + (income - 700000) * 0.10;
        } else {
            tax = 70000 + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double total = tax + cess;
        double net = income - total;

        System.out.printf("Base Tax : Rs %.2f\n", tax);
        System.out.printf("Cess (4%%) : Rs %.2f\n", cess);
        System.out.printf("Total Tax : Rs %.2f\n", total);
        System.out.printf("Net Take-Home : Rs %.2f\n", net);
    }
}
