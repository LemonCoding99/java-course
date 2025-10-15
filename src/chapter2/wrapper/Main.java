package chapter2.wrapper;

public class Main {
    public static void main(String[] args) {
        // 기본형 변수
        int a = 1;
        System.out.println("a = " + a);

        // 참조형 변수
        Person personA = new Person();
        System.out.println("personA = " + personA); // 데이터가 위치한 힙 영역 메모리의 주소값 출력
        // 배열도 참조형 변수
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("arr = " + arr);

        // 래퍼클래스(기본형 변수를 감싸고 있는 클래스)
        // 기본형은 객체처럼 속성, 기능을 가질 수 었지만 객체는 기능을 제공할 수 있음
        // 따라서 기본형을 감싼 객체를 만들어 기능을 제공하면 편리하게 데이터처리를 할 수 있음
        // 참조형 변수이다.
        Integer num = 100;
        System.out.println("num = " + num);
        String numStr = num.toString();

        // 직접 만든 래퍼클래스
        CustomInteger myInteger = new CustomInteger(10);
        String myStrInteger = myInteger.toString();

        // 오토박싱 (기본형  -> 래퍼형)
        Integer num3 = 10;
//        Integer num3 = Integer.valueOf(10);

        // 오토 언박싱 (래퍼형 -> 기본형)
        int num4 = num3;
//        int num4 = num.intValue();
    }
}
