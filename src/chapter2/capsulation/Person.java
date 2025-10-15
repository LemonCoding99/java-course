package chapter2.capsulation;

public class Person {
    // 접근 제어자를 명시하지 않을 경우 default로 설정
    // 모두 private로만 시작하고 나중에 필요한 것만 변경해주기

    // 속성
    public String name;
    private String secret;

    // 생성자
    public Person(String name) {
    this.name = name;
    }

    // 기능
    public void methodA() {}
    public void methodB() {}

    // 게터 : 개체의 속성 값을 반환하는 메소드
    public String getName() {
        return name;
    }

    // 세터 : 개체의 속성 값을 수정하는 메소드
    public void setName(String name) {
        this.name = name;
    }
}
