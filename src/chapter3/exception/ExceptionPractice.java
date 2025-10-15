package chapter3.exeption;

import jdk.nashorn.internal.runtime.ECMAException;

public class ExceptionPractice {

    // 1. 언체크 예외 호출 예시
    public void callUncheckedException() {

            if (true) {
                System.out.println("언체크 예외 발생");
                throw new RuntimeException(); // 컴파일러가 확인X
            }

        // 여기서 예외처리를 하지 않을 경우 main에서도 try 가능
//        try {
//            if (true){
//                System.out.println("언체크 예외 발생");
//                throw new RuntimeException();
//            }
//        } catch (RuntimeException e) {
//            System.out.println("언체크 예외 처리");
//        }
    }

    // 2. 체크 예외 호출 예시
    public void callCheckedException() throws Exception {

            // throws Exception: 상위 클래스에서 예외처리할 것이다
            if (true) {
                System.out.println("체크 예외 발생");
                throw new Exception();
            }

//        try {
//            if (true) {
//                System.out.println("체크 예외 발생");
//                throw new Exception(); // 컴파일러가 확인O -> 예외처리 필요
//            }
//        } catch (Exception e) {
//            System.out.println("체크 예외 처리");
//        }
    }
}
