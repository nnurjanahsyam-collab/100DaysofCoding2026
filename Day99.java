import java.util.Scanner;

public class Day99 {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();

        for (int i = 2; i <= n; i++){
            boolean cek = true;
            for (int j = 2; j < i; j++){
                if(i % j == 0){
                    cek = false;
                    break;

                }
               

            

            }
             if(cek){
                System.out.print(i + " ");
            }

        }

        
    }
    
}
