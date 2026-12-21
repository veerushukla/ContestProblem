package com.ContestProblem;

import java.util.Scanner;

public class Prob01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = 0;

        if (n>=0 && n<=20){
            if(n>=5){
                result = (n*10)+20;
            } else if (n<5 && n>=0) {
                result = n*10;
            }
        }

        System.out.println(result);
    }
}
