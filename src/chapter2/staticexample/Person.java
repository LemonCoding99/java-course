package chapter2.staticexample;

public class Person {

    // 인스턴스 변수(속성)
    String name;

    // static 변수
    static int population = 0;

    // 생성자: 객체가 생성될 때 자동으로 호출되는 메서드
    Person() {
        population++; // 객체가 하나 생성될 때마다  +1
    }

    // 인스턴스 메서드
    void printName(){
        System.out.println("나의 이름은 " + this.name + "입니다");
    }

    // static 메서드
    static void printPopulation() {
        System.out.println("현재 인구 수 = " + population);

//        this.name // 사용불가
//        Person p3 = new Person(); // 인스턴스를 만들 경우 사용가능
    }
}
