package chapter2.capsulation;

public class Main {
    public static void main(String[] args) {
        // 생성자 호출
        Person person = new Person("Lisa");

        // 인스턴스 변수 접근
        person.name = "Lisa";

        // 인스턴스 메서드 접근
        person.methodA();
//        person.methodB(); // private로 설정되어 있어서 불가

        // 게터
        String name = person.getName();
        System.out.println("이름: " + name);

        // 세터
        person.setName("Steve");
        String name2 = person.getName();
        System.out.println("이름: " + name2);
    }
}
