import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int selisih,bb,tb;
        System.out.print("masukkan berat badan:");
        bb= inp.nextInt();
        System.out.print("masukkan tinggi badan:");
        tb= inp.nextInt();
        selisih=tb-bb;
        if(90<= selisih && selisih <= 110){
            System.out.println("berat anda ideal");
        }
        if (selisih<90){
            System.out.println("berat anda overweight ");
        }
        if (selisih>110){
            System.out.println("berat anda underweight");
        }

    }
}