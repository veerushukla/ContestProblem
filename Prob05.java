package com.ContestProblem;

import java.util.Scanner;

public class Prob05 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        String s = sc.next();
        int count = 0;
        int ConsCount = 0;
        for (int i = 0; i < N; i++) {
            if(s.charAt(i)=='R'){
                count++;
                if(count>=ConsCount){
                    ConsCount = count;
                }
            }else {
                count = 0;
            }
        }
        System.out.println(ConsCount);
    }
}
