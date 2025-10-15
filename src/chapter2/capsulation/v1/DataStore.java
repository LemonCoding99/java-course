package chapter2.capsulation.v1;

// 핵 시설 관리하는 개발자

public class DataStore {
    // "B" 문자열이 들어오면 핵폭발 발생
    private String store;

    // 무분별한 세터 : 굳이 세터를 사용하는 의미가 없음 -> 어차피 핵폭발 일어남
    public void setStore(String store) {
        if (store.equals("B")) {
            System.out.println("B가 입력되면 안됩니다.");
        } else {
            this.store = store;
        }
    }
}
