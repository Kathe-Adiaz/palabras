package palindroma;
public class MainPalindroma {
    public static void main(String[] args) {
        Palindroma p = new Palindroma();

        String palabra1 = "Reconocer";
        String palabra2 = "Programar";

        if (p.esPalindromo(palabra1)) {
            System.out.println("La palabra \"" + palabra1 + "\" es un palndromo.");
        } else {
            System.out.println("La palabra \"" + palabra1 + "\" NO es un palindromo.");
        }

        if (p.esPalindromo(palabra2)) {
            System.out.println("La palabra \"" + palabra2 + "\" es un palindromo.");
        } else {
            System.out.println("La palabra \"" + palabra2 + "\" NO es un palindromo.");
        }
    }
}
