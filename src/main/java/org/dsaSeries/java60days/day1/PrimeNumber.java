package org.dsaSeries.java60days.day1;

public class PrimeNumber {
    public static void main(String[] args) {
        //n is greater than 0
        int n = 9;
        int factors = 0;
        if(n<1)
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                if (i * i != n) {
                    factors = factors + 2;
                } else {
                    factors++;
                }
            }
        }
        if (factors > 0) {
            System.out.println(n + " is not a Prime number");
        } else {
            System.out.println(n + " is a Prime number");
        }

    }
}
