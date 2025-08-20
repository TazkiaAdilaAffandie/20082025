import java.util.Scanner;

public class PercabanganSwitchCase {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Masukkan Warna Lampu");
    String lampu = input.next();
       
    switch (lampu) {
        case "merah":
            System.out.println("You should stop");
            break;
    case "kuning":
        System.out.println("You should be ready");
    case "hijau":
    System.out.println("You can go");
        break;
        default:
        System.out.println("Salah ketikk ya");
            break;
    }
}
}
