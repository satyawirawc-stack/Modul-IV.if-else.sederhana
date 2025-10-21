import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int jumBar,totHar,harDis;
        System.out.print("masukkan jumlah barang anda :");
        jumBar= inp.nextInt();
        totHar= jumBar *100000;
        if(totHar>=1000000){
            harDis= totHar-(totHar*10/100);
            System.out.println("anda mendapat diskon 10% ");
            System.out.println("harga barang anda :"+harDis);
        }
        else  {
            System.out.println("Harga barang anda: "+totHar);
        }

    }
}