import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int a,b,c,pyta;
        System.out.print("masukkan sisi a :");
        a= inp.nextInt();
        System.out.print("masukkan sisi b :");
        b= inp.nextInt();
        System.out.print("masukkan sisi c :");
        c= inp.nextInt();
        pyta= (a*a)+(b*b);
        if (pyta==Math.pow(c,2)){
            System.out.println("segitiga dengan sisi "+a+","+b+","+c+" adalah segitiga siku siku");
        }
        else {
            System.out.println("segitiga dengan sisi " +a+","+b+","+c+" adalah bukan segitiga siku siku");
        }
    }
}