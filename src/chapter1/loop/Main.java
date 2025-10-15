package chapter1.loop;

public class Main {

    public static void main(String[] args) {

        // 반복문(for)
        // for (시작 조건; 종결 조건; 조건변화수식) { }
        int customers = 5;
        for (int i = 1; i < customers; i++){
            if (i == 4){
                break; // 탈출버튼
            }
            if (i == 2){
                continue; // 스킵 버튼(재반복)
            }
            System.out.println(i + "번째 손님, 안녕하세요!");
        }

        // 반복문(while)
        int j = 1;
        while(j <= 10){
            System.out.println("안녕하세요!!");
            j++;
        }

        // 반복문(do-while): 종결조건을 반복 전이 아니라 후에 체크
        int k = 1;
        do {
            System.out.println("안녕하세요!!!");
            k++;
        }while(k <= 10);
    }
}
