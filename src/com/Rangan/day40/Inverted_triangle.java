package com.Rangan.day40;

public class Inverted_triangle {
    public static void main(String[] args){
        for (int i = 5; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
