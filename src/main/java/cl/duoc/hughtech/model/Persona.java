package cl.duoc.hughtech.model;

import java.util.Set;
import java.util.HashSet;

public abstract class Persona {

    private static final Set<String> GENEROS_PERMITIDOS = new HashSet<>(Set.of("M", "F"));

    private static final String REGEX_RUN = "\\d{8}";
    private static final String REGEX_VERIFICADOR_RUN = "[\\dK]";

    protected String run;
    protected String verificadorRun;
    protected String primerNombre;
    protected String segundoNombre;
    protected String primerApellido;
    protected String segundoApellido;
    protected String genero;

    public Persona(String run, String verificadorRun, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String genero) {
        this.setRun(run);
        this.setVerificadorRun(verificadorRun);
        this.setPrimerNombre(primerNombre);
        this.setSegundoNombre(segundoNombre);
        this.setPrimerApellido(primerApellido);
        this.setSegundoApellido(segundoApellido);
        this.setGenero(genero);
    }

    public String getRun() {
        return run;
    }

    public void setRun(String run) throws IllegalArgumentException {
        if (run == null) {
            throw new IllegalArgumentException("RUN es null.");
        }
        if (!run.matches(REGEX_RUN)) {
            throw new IllegalArgumentException("RUN sin dígito verificador no contiene exactamente 8 dígitos: " + run);
        }
        this.run = run;
    }

    public String getVerificadorRun() {
        return verificadorRun;
    }

    public void setVerificadorRun(String verificadorRun) throws IllegalArgumentException {
        if (verificadorRun == null) {
            throw new IllegalArgumentException("Dígito verificador es null.");
        }
        if (!verificadorRun.matches(REGEX_VERIFICADOR_RUN)) {
            throw new IllegalArgumentException("Dígito verificador no es ni un nígito ni K: " + verificadorRun);
        }
        this.verificadorRun = verificadorRun;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) throws IllegalArgumentException {
        if (primerNombre == null) {
            throw new IllegalArgumentException("Primer nombre es null.");
        }
        if (primerNombre.isBlank()) {
            throw new IllegalArgumentException("Primer nombre está en blanco.");
        }
        if (primerNombre.length() > 1000) {
            throw new IllegalArgumentException("Longitud de primer nombre mayor a 1000 carácteres.");
        }
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) throws IllegalArgumentException {
        if (this.segundoNombre == null) {
            throw new IllegalArgumentException("Segundo nombre es null.");
        }
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) throws IllegalArgumentException {
        if (primerApellido == null) {
            throw new IllegalArgumentException("Primer apellido es null.");
        }
        if (primerApellido.isBlank()) {
            throw new IllegalArgumentException("Primer apellido está en blanco.");
        }
        if (primerApellido.length() > 1000) {
            throw new IllegalArgumentException("Longitud de primer apellido mayor a 1000 carácteres.");
        }
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) throws IllegalArgumentException {
        if (segundoApellido == null) {
            throw new IllegalArgumentException("Segundo nombre es null.");
        }
        this.segundoApellido = segundoApellido;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) throws IllegalArgumentException {
        if (genero == null) {
            throw new IllegalArgumentException("Genero es null.");
        }
        if (!GENEROS_PERMITIDOS.contains(genero)) {
            throw new IllegalArgumentException("Genero no permitido: " +  genero);
        }
        this.genero = genero;
    }
}
