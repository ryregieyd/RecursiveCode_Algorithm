public class fibonacci {
    static int fibonacciSum(int n) {
        if (n <= 1) {
            return n;        
        } 
        return fibonacciSum(n-1)+fibonacciSum(n-2);
    }
    public static void main(String[] args) {
        for (int n = 0; n < 10 ; n++) {
            System.out.print(" "+ fibonacciSum(n));
        }
    }
}
