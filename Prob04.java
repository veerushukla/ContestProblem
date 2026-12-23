package com.ContestProblem;

import java.util.Scanner;

public class Prob04 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        long b = scan.nextLong();

        int Standard = 10;
        int Premium = 20;
        int VIP = 35;

        String seat = scan.next();

        long tcost = 0;

        if(seat.equals("Standard")){
            tcost = (long) n*Standard;

        } else if (seat.equals("Premium")) {
            tcost = (long) n*Premium;

        } else if (seat.equals("VIP")) {
            tcost = (long) n*VIP;

        }


        if (tcost<=b) {
            System.out.println("Yes");
            System.out.println(b - tcost);
        }else {
            System.out.println("No");
        }
    }
}
