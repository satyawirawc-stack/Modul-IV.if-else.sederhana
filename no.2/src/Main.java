import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int b1, b2;
        System.out.print("bilangan 1:");
        b1= inp.nextInt();
        System.out.print("bilangan 2:");
        b2= inp.nextInt();
        if (b1>b2) {
            System.out.println( b1+" lebih besar dari "+b2);
        }
        if (b1==b2) {
            System.out.println(b1+" sama dengan "+b2);
        }
        if (b1<b2){
            System.out.println(b1+" lebih kecil dari "+b2);
        }

    }
}