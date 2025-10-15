package chapter1.method;

public class Main {
    public static void main(String[] args) {
        // 1. 객체를 객체화(소환)
        Calculator calculator = new Calculator(); // new: class를 객체화시킴

        // 2. 메서드(함수)를 호출
        int a = calculator.sum(1, 2);
        System.out.println(a);

        // void: 반환 값이 없을 때
    }
}
