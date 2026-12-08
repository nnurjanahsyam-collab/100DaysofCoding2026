
import java.util.Scanner;

public class Day98 {
    static int angka(int n){
        if(n <= 1){
            return n;
        }
        return angka(n-1) + angka(n-2);

    }
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int s = p.nextInt(); 
       
        for (int i = 1; i <= s; i++){
            System.out.print(angka(i) + " ");

        }
        

        }
    }
    

