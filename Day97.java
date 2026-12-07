public class Day97 {
    static int num(int n){
        if (n == 1) {
            return n;
            
        }
        System.out.println(n);
        return num(n - 1);

    }
    public static void main(String[] args) {
        System.out.println(num(5));
    }
    
}
