import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a= in.nextInt();
        int b= in.nextInt();
        System.out.println(Method1(a,b));
        System.out.println(Method2(a,b));
        System.out.println(Method3(a,b));
        System.out.println(Method4(a,b));
        if (Math.log10(b)/Math.log10(2)%1==0){
            System.out.println(Method5(a,b));
        }
    }

    static int Method1(int a, int b){
        int sum=0;
        for (int i = 0; i < b; i++) {
            sum+=a;
        }
        return sum;
    }
    static int Method2(int a, int b){
        return (int)(a / (1 / (double) b));
    }
    private static int Method3(double a, double b) {
        if (a == 0 || b == 0) {
            return 0;
        } else if (b > 0) {
            return (int) (a + Method3(a, b - 1));
        }
        return -Method3(a, -b);
    }
    public static int Method4(int a, int b) {
        return (int) Math.pow(10, (Math.log10(a) + Math.log10(b)));
    }
    public static int Method5(int a,int b){
        double k=Math.log10(b)/Math.log10(2);
        return (a <<(int)k);
    }
}
