public class P2_Range_Prime_Badge_Printer {
    public static boolean prime(int num) {
        for(int i = 2; i < num; i++) {
            if(num % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println("Primes (10-30):");
        int count = 0;
        for(int i = 10; i <= 30; i++) {
            if(prime(i)) {
                System.out.print(" " + i + " ");
                count++;
            }
        }
        System.out.println("\n Count: " + count);
    }
}
