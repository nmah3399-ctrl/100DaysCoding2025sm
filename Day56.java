
import java.util.Scanner;

public class Day56 {

    public static void main(String[] args) {
       Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka: ");
        int angka = n.nextInt();
        
        do{
            System.out.println("angka ke "+ angka);
            angka++;
        }while (angka < 12);
        System.out.println("angka berhenti");
    }
 
}
