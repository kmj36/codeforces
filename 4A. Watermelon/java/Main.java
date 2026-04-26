import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kilos = sc.nextInt();
        sc.close();

        System.out.println(kilos % 2 == 0 && kilos > 2 ? "YES" : "NO");
    }
}