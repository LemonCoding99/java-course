package chapter2.finalexample;

public class Main {
    public static void main(String[] args) {

        // final 활용
        final int a =1;
//        a = 2; // final 값은 변경불가
        System.out.println("a = " + a);

        // 상수 활용 방법
        System.out.println("상수 활용: " + Circle.PI);

        // 불변 객체 활용
        final Circle c1 = new Circle(2);
        // 참조 변경은 막아주지만 내부 상태 변경은 막아주지 않음
//        c1 = new Circle(5);
//        c1.radius = 5; // 내부변경 막힘

        System.out.println("c1 = " + c1);

        // 불변 객체의 내부 상태가 변경이 필요할 경우
        Circle c2 = new Circle(10); // 생성자
        Circle c3 = c2.changeRadius(20); // 기능 활용

    }
}
