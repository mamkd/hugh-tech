package cl.duoc.hughtech.model;

public abstract class UtilsValidacion {

    public static boolean validarTextoGenerico(String textoPorValidar, String nombreValor, int longitudMaxima) throws IllegalArgumentException {
        if (textoPorValidar == null) {
            throw new IllegalArgumentException(nombreValor + " es null.");
        }
        if (textoPorValidar.isBlank()) {
            throw new IllegalArgumentException(nombreValor + " está en blanco.");
        }
        if (textoPorValidar.length() > longitudMaxima) {
            throw new IllegalArgumentException(nombreValor + " excede los " + longitudMaxima + " carácteres.");
        }
        return true;
    }

}
