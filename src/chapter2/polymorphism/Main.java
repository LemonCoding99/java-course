package chapter2.polymorphism;

public class Main {
    public static void main(String[] args) {
        // 다형성 활용
        Animal animal1 = new Cat();
        Animal animal2 = new Dog();

        animal1.exist();
        animal1.makesound();

        animal2.exist();
        animal2.makesound();

        // 업캐스팅 주의사항: 부모타입으로 데이터를 다룰 수 있지만 자식 클래스의 고유 기능을 활용할 수 없다.
        // 사용하려면 다운캐스팅 필요
//        animal1.scratch();
//        animal2.wag();

        //다운캐스팅
        Cat cat = (Cat) animal1;
        cat.scratch();

        Dog dog = (Dog) animal2;
        dog.wag();

        // 잘못된 다운캐스팅 문제
        // 잘못된 다운캐스팅은 컴파일 단계에서 감지할 수 없음
//        Cat cat2 = (Cat) animal2; // animal2 = Dog;
//        cat2.scratch();

        // 다운캐스팅 instanceof 활용 방법
        if (animal2 instanceof Cat) {
            Cat cat2 = (Cat) animal2;
            cat2.scratch();
        } else {
            System.out.println("객체가 고양이가 아닙니다!");
        }

        Animal[] animals = {new Cat(), new Dog(), new Cat()};
        for (Animal animal : animals) {
            System.out.println(":::");
            animal.makesound();
        }
    }
}