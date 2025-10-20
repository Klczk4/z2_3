import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner klaw = new Scanner(System.in);
    System.out.println("Podaj liczbe a: ");
    int a = klaw.nextInt();
    System.out.println("Podaj liczbe b: ");
    int b = klaw.nextInt();
    System.out.println("Liczby a, b: " + a + ", " + b + "\nSuma liczb: " + (a + b));
  }
}