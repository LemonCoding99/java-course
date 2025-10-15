package chapter2.interitance;

public class Child extends Parent {
    public String familyName = "gygim";

    public Child(){
        super();
        System.out.println("자식 생성자");
    }

    public void superTest() {
        System.out.println(super.familyName); // super를 이용하면 바로 parent 접근
    }

    // 확장: 부모클래스의 기능 유지하면서 자식 클래스에서 확장
    public void showSocialMedia() {
        System.out.println("SNS에서 우리 가문을 소게합니다");
    }

    // 매서드 오버라이딩: 부모클래스의 기능 재정의
    @Override
    public void introduceFamily() {
        System.out.println("오버라이드");
    }
}
