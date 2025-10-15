package chapter2.interitance.abstractexample;

public class Cat extends Animal {
    @Override // 오버라이딩 필요
    public void eat() {
        System.out.println("냠냠!");
    }
}
