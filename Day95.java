public class Day95 {
    static int angka(int a, int b){
        return a + b;

    }
    static int num(int a , int b){
        return a - b;

    }
    static int main(int a , int b) {
        return a * b;
        
    }
    static int nilai(int a , int b) {
        return a / b;
        
    }

    public static void main(String[] args) {
        System.out.println("Penjumlahan: " + angka(3,5));
        System.out.println("Pengurangan: " + num(6,5));
        System.out.println("Perkalian: " + main(10,5));
        System.out.println("Pembagian: " + nilai(3,2));
    }  
}
