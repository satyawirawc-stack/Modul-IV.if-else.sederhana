import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        double uts1,uts2,uas,nilaiTot;
        System.out.print("nilai us1 1:");
        uts1 = inp.nextInt();
        System.out.print("nilai us1 2:");
        uts2 = inp.nextInt();
        System.out.print("nilai uas  :");
        uas= inp.nextInt();
        nilaiTot = 0.3 * uts1 + 0.3 * uts2 + 0.4 * uas;
        if (nilaiTot<50){
            System.out.println("Nilai final : E");
        }
        if (50<=nilaiTot&&nilaiTot<55){
            System.out.println("Nilai final : D");
        }
        if (55<=nilaiTot&&nilaiTot<65){
            System.out.println("Nilai final : C");
        }
        if (65<=nilaiTot&&nilaiTot<80){
            System.out.println("Nilai final : B");
        }
        if (nilaiTot>=80){
            System.out.println("Nilai final : A");
        }
    }
}