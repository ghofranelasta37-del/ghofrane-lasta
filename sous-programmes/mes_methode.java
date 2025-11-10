import java.util.Scanner;

public class mes_methode {
    public static int lecteurN() {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("donner n");
            n = sc.nextInt();
        } while (n <= 0);
        return n;

    }

    public static int compter(int n) {
        String ch;
        ch = String.valueOf(n);
        return (ch.length());
    }

    public static int compter1(int n) {
        int i = 0;
        while (n != 0) {
            n = n / 10;
            i++;
        }
        return i;

    }

    public static dooble calculesomme(int n) {
        int i;
        int x;
        double s;
        s = 0;
        for (i = 1; i <= x; i++) {
            s = s + Math.pow(i, 2);
        }
        return s;
    }

    public static boolean estArmstrong(int n) {
        double s;
        int u, d, c;
        double b = n;
        u = n % 10;
        c = n / 100;
        n = n / 10;
        d = n % 10;
        s = Math.pow(u, 3) + Math.pow(d, 3) + Math.pow(c, 3);
        if (s == b) {
            return true;
        } else {
            return false;
        }

    }

    public static float puissance(float x, int n) {
        float res;
        res = 1;
        for (int i = 1; i <= n; i++) {
            res = x * i;
        }
        return res;
    }

    public static int fact(int n) {
        int f;
        f = 1;
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        return f;
    }
}
