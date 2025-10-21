import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("masukkan angka  :");
        int angka= inp.nextInt();

        if (angka % 2==0) {
            System.out.println(angka+" adalah angka genap");
        }
        else{
            System.out.println(angka+" adalah angka ganjil");
        }

    }
}