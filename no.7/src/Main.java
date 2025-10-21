import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int b1,b2,b3;
        System.out.println("Masukkan bilangan pertama :");
        b1= inp.nextInt();
        System.out.println("Masukkan bilangan kedua   :");
        b2= inp.nextInt();
        System.out.println("Masukkan bilangan ketiga  :");
        b3= inp.nextInt();
        if (b3>b2 && b2>b1){
            System.out.println("urutan nya adalah :"+b1+", "+b2+", dan "+b3);
        }
        if (b2>b3 && b3>b1){
            System.out.println("urutan nya adalah :"+b1+", "+b3+", dan "+b2);
        }
        if (b1>b2 && b2>b3){
            System.out.println("urutan nya adalah :"+b3+", "+b2+", dan "+b1);
        }
        if (b2>b1&&b1>b3){
            System.out.println("urutan nya adalah :"+b3+", "+b1+", dan "+b2);
        }
        if (b1 > b3 && b3 > b2){
            System.out.println("urutan nya adalah :"+b2+", "+b3+", dan "+b1);
        }
        if (b3 > b1 && b1 > b2){
            System.out.println("urutan nya adalah :"+b2+", "+b1+", dan "+b3);
        }
    }
}