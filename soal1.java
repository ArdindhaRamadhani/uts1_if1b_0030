
import java.util.Scanner;

public class soal1 {

    public static void main(String[] args) {
        Scanner arin = new Scanner(System.in);

        System.out.println("masukan gaji pokok");
        double gajiPokok = arin.nextDouble();

        System.out.println("masukan tunjangan transport");
        double tunjanganTransport = arin.nextDouble();

        System.out.println("masukan tunjangan makan");
        double tunjanganMakan = arin.nextDouble();

        double diskon = gajiPokok * 0.10;

        double gajiBersih = 0;
        gajiBersih = diskon + tunjanganMakan + tunjanganTransport;

        System.out.println("hasil gaji bersih" + gajiBersih);

    }
}
