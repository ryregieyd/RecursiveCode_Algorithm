public class factorial{
    static int sum(int n){
    if (n==1){
        return 1;
    }return n * sum(n-1);
    }
    public static void main(String[] args) throws Exception {
    int n = 4;
    int hasil = sum(n);
    System.out.println(hasil);
    }
}
