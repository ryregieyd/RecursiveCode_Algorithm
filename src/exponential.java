public class exponential{
    static int pangkat (int a,int n) {
        if (n==0){
            return 1;
        }return a * pangkat(a, n-1);
        }
        public static void main(String[] args) throws Exception {
        int a = 2;
        int n = 0;
        System.out.println(pangkat(a, n));
        }
}