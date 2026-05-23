import java.util.Arrays;
import java.util.Random;

public class Main
{
    public static void main(String[] args) {
        int n = 1; //change n to any number to verify with solution
        int procedureOutput = procedure(n);
        

        System.out.println("prime(" + n + ") returns " + prime(n));
        System.out.println("procedure(" + n + ") produces " + procedureOutput);
    }

    // function i wrote, identical to test
    public static int procedure(int n) {
        int num;
        if (n == 0) {
            return prime(0) + 1;
        }
        else {
            num = 1;
            int j = n;
            for (int i = 0; i < j; i++) {
                num *= prime(n);
                n--;
            }
        }
        return num + 1;

    }

    // arbitrary function described in exam problem, produces identical output as exam function
    public static int prime(int n) {
        int count = 0;
        int num = 1;

        while (count < n) {
            num++;
            if (isPrime(num)) {
                count++;
            }
        }

        return num;
    }

    // helper function used by 'prime' function, needed for calculation
    public static boolean isPrime(int num) {
        if (num < 2) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

}
