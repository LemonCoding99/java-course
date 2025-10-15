package chapter2.interfaceexample;

public class Main {
    public static void main(String[] args) {

        // 인스턴스화
        LuxuryCar luxuryCar = new LuxuryCar();
        SpeedCar speedCar = new SpeedCar();

        // 활용
//        luxuryCar.move();
//        luxuryCar.stop();

//        speedCar.move(); // 사용불가
//        speedCar.stop(); // 사용불가
//        speedCar.drive();

        luxuryCar.drive();
        speedCar.drive();

        luxuryCar.stop();
        speedCar.stop();

        luxuryCar.charge();
        speedCar.autoParking();
    }
}
