package chapter1.operator;

public class Main {
    public static void main(String[] args) {

        int a = 10;
        int b = 3;

        // 기본적인 사칙연산
        int sum = a + b;
        System.out.println("sum = " + sum);
        int sub = a - b;
        System.out.println("sub = " + sub);
        int mul = a * b;
        System.out.println("mul = " + mul);
        // 몫만 구하기
        int div = a / b;
        System.out.println("div = " + div);
        // 소수점까지 구하기
        double div2 = a / 3.0;
        System.out.println("div2 = " + div2);

        //모듈러 연산자(나머지 연산) - %
        int mod = a % b;
        System.out.println("mod = " + mod);
        // 시간 연산
        int mod2 = (10 + 5) % 12;
        System.out.println("mod2 = " + mod2);
        // 짝수홀수 연산
        int mod3 = 6 % 2;
        System.out.println("mod3 = " + mod3);
        int mod4 = 7 % 2;
        System.out.println("mod4 = " + mod4);

        // 대입 연산자
        int num = 5;
        // 복합 대입 연산자
        num += 3; // num = num + 3;
        System.out.println("num = " + num);
        num -= 2;
        System.out.println("num = " + num);
        num *= 2;
        System.out.println("num = " + num);
        num /= 3;
        System.out.println("num = " + num);
        num %= 3;
        System.out.println("num = " + num);

        // 증감 연산자
        num = 1;
        num++; // +1
        num--; // +1
        num--; // -1
        num--; // -1
        System.out.println("num = " + num);

        // 전위연산(++i): 연산 후 사용
        int intBox = 5;
        System.out.println("++intBox = " + ++intBox); // ++intBox = 6
        // 후위연산(i++): 사용 후 연산
        int intBox2= 5;
        System.out.println("intBox2++ = " + intBox2++); // intBox2++ = 5
        System.out.println("intBox2 = " + intBox2); // intBox2 = 6

        // 비교 연산자
        // 같음 연산자(=): 같으면 True, 다르면 False
        System.out.println("10 == 10: " +(10 == 10));
        // 다름 연산자(!=): 다르면 True, 같으면 False
        System.out.println("10 != 5: " + (10 != 5));
        // 크기비교 연산자
        System.out.println("10 < 5: " + (10 < 5)); // false
        System.out.println("10 >= 10: " + (10 >= 10)); // True
        System.out.println("10 <= 5: " + (10 <= 5)); // false

        // 논리 연산자
        // AND 연산(&&): 두 조건이 모두 참일 때 true 반환
        System.out.println("true && true: " + (true && true)); // true
        System.out.println("true && false: " + (true && false)); // false
        // OR 연산자(||): 두 조건 중 하나라도 참이라면 true 반환
        System.out.println("true || false: " + (true || false)); // true(첫 번째가 true일 경우 두번째것 확인x)
        System.out.println("true || true: " + (true || true)); // true
        System.out.println("true || false: " + (true || false)); // false
        // NOT 연산자(!): true -> false , false -> true
        System.out.println("!true: " +(!true));

        // 연산자 우선순위
        // 기본 연산자 우선순위(산술 -> 비교 -> 논리 -> 대입)
        boolean flag = ((10 + 5) > 12) && true;
        System.out.println(flag); // true
        // 논리 연산자 우선순위
        boolean result = true || (false && false);
        System.out.println(result); // true
        boolean result2 = true || (false && (!false));
        System.out.println(result2); // true

        // 문자열 비교 : .equals() 사용(동등성, 동일성 문제)
        String text = "hello";
        String text2 = "Hello";
        // 나쁜예: (text == text2)
        boolean isEqual = text.equals(text2);
        System.out.println("is equal = "+ isEqual);
    }
}
