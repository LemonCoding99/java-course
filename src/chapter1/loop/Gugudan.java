package chapter1.loop;

import java.util.Scanner;

public class Gugudan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("출력할 구구단 단수를 입력하세요(2~9): ");
        int number = scanner.nextInt();

        if (number < 2 || number > 9) {
            System.out.println("2에서 9 사이의 숫자를 입력하세요");
        } else {
            System.out.println("==== " + number + "단 ====");
            int i = 1;
            while(i <= 9) {
                System.out.println(number + " x " + i + " = " + (number * i));
                i++;
            }
        }
    }
}
