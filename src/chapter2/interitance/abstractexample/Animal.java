package chapter2.interitance.abstractexample;

// 추상 클래스 선언
// 추상클래스: 공통 기능을 제공하면서 하위 클래스에 특정 메서드 구현을 강제하기 위해 사용
abstract class Animal {

    public String name;

    abstract void eat();

    public void sleep() {
        System.out.println("쿨쿨..");
    }
}
