import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        int ticet = 15789; // 1 билет=15789 руб.
        int bonus = 20; //1 миля=20 руб.
        int mile = ticet / bonus;
        System.out.println("Количество миль=" + mile);
    }
}