import java.util.Random;
import java.util.Scanner;

public class SayiTahminOyunu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== SAYI TAHMİN OYUNU ===");
        System.out.println("Zorluk seç:");
        System.out.println("1 - Kolay (10 hak)");
        System.out.println("2 - Orta (7 hak)");
        System.out.println("3 - Zor (5 hak)");

        int hak = 0;
        int secim = scanner.nextInt();

        switch (secim) {
            case 1:
                hak = 10;
                break;
            case 2:
                hak = 7;
                break;
            case 3:
                hak = 5;
                break;
            default:
                System.out.println("Geçersiz seçim, otomatik ORTA seçildi.");
                hak = 7;
        }

        int sayi = random.nextInt(100) + 1;
        int tahmin;
        int deneme = 0;

        System.out.println("1 ile 100 arasında bir sayı tuttum.");

        while (hak > 0) {
            System.out.print("Tahminin: ");
            tahmin = scanner.nextInt();
            deneme++;
            hak--;

            if (tahmin == sayi) {
                int skor = 100 - deneme * 10;
                if (skor < 10) {
                    skor = 10;
                }

                System.out.println("Doğru bildin!");
                System.out.println("Deneme sayısı: " + deneme);
                System.out.println("Skorun: " + skor);
                scanner.close();
                return;
            } else if (tahmin < sayi) {
                System.out.println("Daha büyük bir sayı dene.");
            } else {
                System.out.println("Daha küçük bir sayı dene.");
            }

            System.out.println("Kalan hak: " + hak);
        }

        System.out.println("Hakkın bitti!");
        System.out.println("Doğru sayı: " + sayi);

        scanner.close();
    }
}