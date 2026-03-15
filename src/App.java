import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap inBuzz and isFizz:");
        int nhap = scanner.nextInt();
        String ketqua = tachbien.fizzBuzz(nhap);
        System.out.println("ket qua la:"+ketqua);;
        scanner.close();
    }
}
