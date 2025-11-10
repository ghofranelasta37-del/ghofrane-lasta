import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float res, x;
        int n;
        System.out.print("Entrez la valeur de x  : ");

        x = sc.nextFloat();
        System.out.print("Entrez la valeur de n  : ");
        n = sc.nextInt();
        res = mes_methode.puissance(x, n);
        System.out.println(x + "^" + n + " = " + res);
    }
}
