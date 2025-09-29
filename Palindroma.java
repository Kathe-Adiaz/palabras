package palindroma;
public class Palindroma {
    public boolean esPalindromo(String palabra) {
        palabra = palabra.toLowerCase().replaceAll("\\s+", ""); 
        return verificar(palabra, 0, palabra.length() - 1);
    }

    private boolean verificar(String palabra, int inicio, int fin) {
        if (inicio >= fin) {
            return true; 
        }
        if (palabra.charAt(inicio) != palabra.charAt(fin)) {
            return false; 
        }
        return verificar(palabra, inicio + 1, fin - 1); 
    }
}
