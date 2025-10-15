package chapter1.condition;

public class Main {
    public static void main(String[] args) {
        //조건문: 참과 거짓에 따라 명령문 실행될지 결정
        // 신호등 예시
        String light = "초록불";
        if (light.equals("초록불")) {
            System.out.println("건너세요");
        } else if(light.equals("노란불")){
            System.out.println("주의하세요!");
        } else {
            System.out.println("멈추세요!");
        }
        System.out.println("...");

        // switch문: 값에 따라 여러 동작 수행
        int number = 1;
        switch(number){
            case 1:
                System.out.println("1입니다");
                break; // 탈출 버튼
            case 2:
                System.out.println("2입니다");
                break;
            default: // 위의 값들과 일치하지 않을 때 실행할 코드
                System.out.println("1도 아니고 2도 아닙니다");
                break;
        }
    }
}
