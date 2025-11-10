import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier positif : ");
        int n, f;
        n = sc.nextInt();
        f = mes_methode.fact(n);
        System.out.println("La factorielle de " + n + " est : " + f);
    }
}
